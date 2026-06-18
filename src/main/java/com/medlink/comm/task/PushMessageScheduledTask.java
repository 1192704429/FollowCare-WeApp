package com.medlink.comm.task;

import com.medlink.comm.module.medical_record.entity.MedicalRecord;
import com.medlink.comm.module.medical_record.service.MedicalRecordService;
import com.medlink.comm.module.patient_template_bind.entity.PatientTemplateBind;
import com.medlink.comm.module.patient_template_bind.service.PatientTemplateBindService;
import com.medlink.comm.module.push_record.entity.PushRecord;
import com.medlink.comm.module.push_record.service.PushRecordService;
import com.medlink.comm.module.push_template_item.entity.PushTemplateItem;
import com.medlink.comm.module.push_template_item.service.PushTemplateItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * @author wuming
 * @description: 消息推送定时任务
 */
@Slf4j
@Component
public class PushMessageScheduledTask {

    @Autowired
    private PatientTemplateBindService patientTemplateBindService;

    @Autowired
    private PushTemplateItemService pushTemplateItemService;

    @Autowired
    private PushRecordService pushRecordService;

    @Autowired
    private MedicalRecordService medicalRecordService;

    /**
     * 每分钟执行一次，检查需要推送的消息
     */
    @Scheduled(cron = "0 * * * * ?")
    public void checkAndPushMessages() {
        try {
            log.info("========== 开始执行消息推送定时任务 ==========");
            
            // 1. 查询状态为0的患者模版绑定记录
            PatientTemplateBind queryEntity = new PatientTemplateBind();
            queryEntity.setStatus(0);
            List<PatientTemplateBind> bindList = patientTemplateBindService.listQuery(queryEntity);
            
            if (bindList == null || bindList.isEmpty()) {
                log.info("没有找到状态为0的患者模版绑定记录");
                return;
            }
            
            log.info("找到 {} 条状态为0的患者模版绑定记录", bindList.size());
            
            // 2. 获取当前时间（精确到分钟）
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime nowMinute = now.withSecond(0).withNano(0);
            
            // 3. 遍历每条绑定记录
            for (PatientTemplateBind bind : bindList) {
                try {
                    // 获取模版ID
                    Long templateId = bind.getTemplateId();
                    if (templateId == null) {
                        log.warn("绑定记录ID {} 的模版ID为空，跳过", bind.getId());
                        continue;
                    }
                    
                    // 获取起始日期
                    LocalDateTime startDate = bind.getStartDate();
                    if (startDate == null) {
                        log.warn("绑定记录ID {} 的起始日期为空，跳过", bind.getId());
                        continue;
                    }
                    
                    // 起始日期精确到分钟
                    LocalDateTime startDateMinute = startDate.withSecond(0).withNano(0);
                    
                    // 4. 查询该模版的所有阶段配置
                    PushTemplateItem itemQuery = new PushTemplateItem();
                    itemQuery.setTemplateId(templateId);
                    List<PushTemplateItem> itemList = pushTemplateItemService.listQuery(itemQuery);
                    
                    if (itemList == null || itemList.isEmpty()) {
                        log.warn("模版ID {} 没有找到阶段配置，跳过", templateId);
                        continue;
                    }
                    
                    // 5. 遍历每个阶段配置
                    for (PushTemplateItem item : itemList) {
                        try {
                            // 获取偏移天数（正数表示往后推，负数表示往前推）
                            Integer offsetDays = item.getOffsetDays();
                            if (offsetDays == null) {
                                log.warn("阶段配置ID {} 的偏移天数为空，跳过", item.getId());
                                continue;
                            }
                            
                            // 计算推送时间：起始日期 + 偏移天数
                            // plusDays() 方法支持负数：正数往后推（未来），负数往前推（过去）
                            LocalDateTime pushTime = startDateMinute.plusDays(offsetDays);
                            
                            log.info("阶段配置ID={}, 起始日期={}, 偏移天数={}, 计算推送时间={}",
                                item.getId(), startDateMinute, offsetDays, pushTime);
                            
                            // 6. 判断当前时间是否等于推送时间（精确到分钟）
                            if (nowMinute.equals(pushTime)) {
                                log.info("匹配到推送时间：绑定ID={}, 模版ID={}, 阶段ID={}, 推送时间={}", 
                                    bind.getId(), templateId, item.getId(), pushTime);
                                
                                // 7. 检查是否已经推送过（避免重复推送）
                                // 查询该绑定ID的所有推送记录
                                PushRecord checkQuery = new PushRecord();
                                checkQuery.setBindId(bind.getId());
                                List<PushRecord> existingRecords = pushRecordService.listQuery(checkQuery);
                                // 检查是否已经存在相同绑定ID、相同推送内容和相同推送时间的记录
                                boolean alreadyPushed = existingRecords.stream()
                                    .anyMatch(r -> {
                                        if (!r.getBindId().equals(bind.getId())) {
                                            return false;
                                        }
                                        // 比较推送内容
                                        String existingContent = r.getPushContent();
                                        String newContent = item.getPushContent();
                                        if (existingContent == null || newContent == null) {
                                            return false;
                                        }
                                        if (!existingContent.equals(newContent)) {
                                            return false;
                                        }
                                        // 比较推送时间（精确到分钟）
                                        if (r.getPushTime() == null) {
                                            return false;
                                        }
                                        LocalDateTime existingPushTime = r.getPushTime().withSecond(0).withNano(0);
                                        return existingPushTime.equals(pushTime);
                                    });
                                
                                if (alreadyPushed) {
                                    log.info("绑定ID={}, 阶段ID={}, 推送时间={} 的推送记录已存在，跳过", 
                                        bind.getId(), item.getId(), pushTime);
                                    continue;
                                }
                                
                                // 8. 获取患者ID（通过就诊记录ID查询）
                                Long patientId = null;
                                if (bind.getRecordId() != null) {
                                    MedicalRecord medicalRecord = medicalRecordService.getById(bind.getRecordId());
                                    if (medicalRecord != null) {
                                        patientId = medicalRecord.getPatientId();
                                    }
                                }
                                
                                if (patientId == null) {
                                    log.warn("绑定记录ID {} 无法获取患者ID，跳过推送", bind.getId());
                                    continue;
                                }
                                
                                // 9. 创建推送记录
                                PushRecord pushRecord = new PushRecord();
                                pushRecord.setBindId(bind.getId());
                                pushRecord.setPatientId(patientId);
                                pushRecord.setPushContent(item.getPushContent());
                                pushRecord.setPushTime(nowMinute);
                                pushRecord.setReadStatus(0); // 0: 未读
                                pushRecord.setCreateTime(LocalDateTime.now());
                                
                                // 生成推送编号
                                String pushNo = generatePushNo();
                                pushRecord.setPushNo(pushNo);
                                
                                // 10. 保存推送记录
                                boolean success = pushRecordService.save(pushRecord);
                                if (success) {
                                    log.info("成功创建推送记录：推送编号={}, 绑定ID={}, 患者ID={}", 
                                        pushNo, bind.getId(), patientId);
                                } else {
                                    log.error("创建推送记录失败：绑定ID={}, 患者ID={}", bind.getId(), patientId);
                                }
                            }
                        } catch (Exception e) {
                            log.error("处理阶段配置ID {} 时发生异常：{}", item.getId(), e.getMessage(), e);
                        }
                    }
                } catch (Exception e) {
                    log.error("处理绑定记录ID {} 时发生异常：{}", bind.getId(), e.getMessage(), e);
                }
            }
            
            log.info("========== 消息推送定时任务执行完成 ==========");
        } catch (Exception e) {
            log.error("消息推送定时任务执行异常：{}", e.getMessage(), e);
        }
    }

    /**
     * 生成推送编号：PR + yyyyMMdd + 4位序号
     */
    private String generatePushNo() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 查询所有推送记录
        List<PushRecord> allRecords = pushRecordService.listQuery(new PushRecord());
        // 过滤出当天的记录（根据pushNo前缀或createTime）
        long todayCount = allRecords.stream()
                .filter(r -> {
                    if (r.getPushNo() != null && r.getPushNo().startsWith("PR" + dateStr)) {
                        return true;
                    }
                    // 如果没有pushNo，根据createTime判断
                    if (r.getCreateTime() != null) {
                        String createDateStr = r.getCreateTime().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
                        return createDateStr.equals(dateStr);
                    }
                    return false;
                })
                .count();
        // 生成序号（从1开始，4位数字，不足补0）
        String sequence = String.format("%04d", todayCount + 1);
        return "PR" + dateStr + sequence;
    }
}
