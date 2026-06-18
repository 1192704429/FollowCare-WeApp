package com.medlink.comm.module.consult_record.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.medlink.comm.common.Result;
import com.medlink.comm.module.consult_record.entity.ConsultRecord;
import com.medlink.comm.module.consult_record.service.ConsultRecordService;
import com.medlink.comm.module.medical_knowledge.entity.MedicalKnowledge;
import com.medlink.comm.module.medical_knowledge.service.MedicalKnowledgeService;
import com.medlink.comm.util.DeepSeekUtil;
import com.medlink.comm.util.JwtUtil;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import com.medlink.comm.vo.SelectVO;

/**
 * @author wuming
 * @description: 咨询问答管理Controller
 */
@RestController
@RequestMapping("/consult_record")
public class ConsultRecordController {

    @Autowired
    private ConsultRecordService consultRecordService;

    @Autowired
    private MedicalKnowledgeService medicalKnowledgeService;

    @Autowired
    private DeepSeekUtil deepSeekUtil;

    @Autowired
    private JwtUtil<LoginUser> jwtUtil;

    /**
     * 分页查询咨询问答管理列表
     * 管理员可以看到全部数据，医生只能看到自己的数据
     */
    @PostMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer current,
                       @RequestParam(defaultValue = "10") Integer size,
                       @RequestBody(required = false) ConsultRecord entity,
                       @RequestHeader(value = "Authorization", required = false) String token) {
        if (entity == null) {
            entity = new ConsultRecord();
        }
        // 从token中获取当前登录用户信息
        try {
            if (token != null) {
                // 处理 Bearer 前缀
                String actualToken = token;
                if (token.startsWith("Bearer ")) {
                    actualToken = token.substring(7);
                }
                LoginUser loginUser = jwtUtil.parseToken(actualToken, LoginUser.class);
                if (loginUser != null && loginUser.getId() != null) {
                    // 只有非管理员（医生）才需要按doctorId过滤
                    // role为"admin"表示管理员，可以看到全部数据
                    if (loginUser.getRole() == null || !"admin".equals(loginUser.getRole())) {
                        entity.setDoctorId(loginUser.getId());
                    }
                }
            }
        } catch (Exception e) {
            // token解析失败，忽略
        }
        return Result.success(consultRecordService.pageQuery(current, size, entity));
    }

    /**
     * 查询所有咨询问答管理列表
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) ConsultRecord entity) {
        if (entity == null) {
            entity = new ConsultRecord();
        }
        List<ConsultRecord> list = consultRecordService.listQuery(entity);
        return Result.success(list);
    }

    /**
     * 根据ID查询咨询问答管理
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        ConsultRecord consultRecord = consultRecordService.getById(id);
        if (consultRecord == null) {
            return Result.error("咨询问答管理不存在");
        }
        return Result.success(consultRecord);
    }

    /**
     * 新增咨询问答管理
     */
    @PostMapping
    public Result save(@RequestBody ConsultRecord consultRecord) {
        consultRecord.setCreateTime(LocalDateTime.now());
        // 如果咨询编号为空，自动生成
        if (consultRecord.getConsultNo() == null || consultRecord.getConsultNo().trim().isEmpty()) {
            String consultNo = generateConsultNo();
            consultRecord.setConsultNo(consultNo);
        }
        boolean success = consultRecordService.save(consultRecord);
        if (success) {
            return Result.success("新增成功", consultRecord);
        }
        return Result.error("新增失败");
    }

    /**
     * 更新咨询问答管理
     */
    @PutMapping
    public Result update(@RequestBody ConsultRecord consultRecord) {
        boolean success = consultRecordService.updateById(consultRecord);
        if (success) {
            return Result.success("更新成功", consultRecord);
        }
        return Result.error("更新失败");
    }

    /**
     * 医生回复接口
     */
    @PostMapping("/reply")
    public Result reply(@RequestBody DoctorReplyRequest request,
                        @RequestHeader(value = "Authorization", required = false) String token) {
        if (request == null || request.getId() == null) {
            return Result.error("咨询记录ID不能为空");
        }
        if (request.getDoctorReply() == null || request.getDoctorReply().trim().isEmpty()) {
            return Result.error("回复内容不能为空");
        }
        
        // 从token中获取当前登录医生ID
        Long doctorId = null;
        try {
            if (token != null) {
                String actualToken = token;
                if (token.startsWith("Bearer ")) {
                    actualToken = token.substring(7);
                }
                LoginUser loginUser = jwtUtil.parseToken(actualToken, LoginUser.class);
                if (loginUser != null && loginUser.getId() != null) {
                    doctorId = loginUser.getId();
                }
            }
        } catch (Exception e) {
            return Result.error("获取登录信息失败");
        }
        
        if (doctorId == null) {
            return Result.error("请先登录");
        }
        
        // 查询咨询记录
        ConsultRecord consultRecord = consultRecordService.getById(request.getId());
        if (consultRecord == null) {
            return Result.error("咨询记录不存在");
        }
        
        // 验证是否为当前医生的咨询记录
        if (!doctorId.equals(consultRecord.getDoctorId())) {
            return Result.error("无权操作此咨询记录");
        }
        
        // 验证状态是否为待医生回复
        if (consultRecord.getReplyStatus() == null || consultRecord.getReplyStatus() != 1) {
            return Result.error("该咨询记录不需要医生回复");
        }
        
        // 更新回复内容和状态
        consultRecord.setDoctorReply(request.getDoctorReply().trim());
        consultRecord.setReplyStatus(2); // 医生已回复
        
        boolean success = consultRecordService.updateById(consultRecord);
        if (success) {
            return Result.success("回复成功", consultRecord);
        }
        return Result.error("回复失败");
    }

    /**
     * 根据ID删除咨询问答管理
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = consultRecordService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 批量删除咨询问答管理
     */
    @DeleteMapping("/batch")
    public Result deleteBatch(@RequestBody List<Long> ids) {
        boolean success = consultRecordService.removeByIds(ids);
        if (success) {
            return Result.success("批量删除成功");
        }
        return Result.error("批量删除失败");
    }

    /**
     * 下拉数据接口：sys_user（医生）
     */
    @GetMapping("/select/listSysDoctor")
    public Result listSysDoctor() {
        List<SelectVO> list = consultRecordService.listSysDoctor();
        return Result.success(list);
    }

    /**
     * 下拉数据接口：mini_patient
     */
    @GetMapping("/select/listMiniPatient")
    public Result listMiniPatient() {
        List<SelectVO> list = consultRecordService.listMiniPatient();
        return Result.success(list);
    }

    /**
     * 智能咨询接口（基于知识库语义匹配）
     * @param request 请求参数
     * @return 咨询结果
     */
    @PostMapping("/smartConsult")
    public Result smartConsult(@RequestBody SmartConsultRequest request) {
        if (request == null) {
            return Result.error("请求参数不能为空");
        }
        if (request.getQuestion() == null || request.getQuestion().trim().isEmpty()) {
            return Result.error("问题不能为空");
        }
        if (request.getPatientId() == null || request.getDoctorId() == null) {
            return Result.error("患者ID和医生ID不能为空");
        }
        
        String question = request.getQuestion().trim();
        Long patientId = request.getPatientId();
        Long doctorId = request.getDoctorId();

        try {
            // 1. 查询所有状态为1的就诊知识标题
            MedicalKnowledge queryEntity = new MedicalKnowledge();
            queryEntity.setStatus(1); // 状态为1（启用）
            queryEntity.setKnowledgeType(0); // 知识类型为0（就诊知识）
            List<MedicalKnowledge> knowledgeList = medicalKnowledgeService.listQuery(queryEntity);
            
            // 提取标题数组
            List<String> titleList = knowledgeList.stream()
                    .map(MedicalKnowledge::getTitle)
                    .filter(title -> title != null && !title.trim().isEmpty())
                    .collect(Collectors.toList());
            
            System.out.println("========== 智能咨询请求开始 ==========");
            System.out.println("用户问题: " + question);
            System.out.println("知识库标题数量: " + titleList.size());
            
            // 2. 构建语义匹配提示词
            String systemPrompt = "### 角色\n" +
                    "你是一个【知识库标题语义匹配器】。你的任务是：把\"用户问题\"与\"候选标题数组\"做语义匹配，判断是否命中知识库标题。\n\n" +
                    "### 输入\n" +
                    "- userQuestion：用户输入的问题文本\n" +
                    "- titleList：字符串数组，内容为系统知识库【标题集合】（标题为最终标准值，严禁改写）\n\n" +
                    "### 规则（必须遵守）\n" +
                    "1. 只能在 titleList 里选择命中项：**禁止生成新标题**、禁止改写/同义改写、禁止补充说明。\n" +
                    "2. 语义匹配优先：允许同义、近义、口语化表达、错别字、简写，但必须语义一致。\n" +
                    "3. 命中阈值：只有在\"高度相关/基本等价\"时才算命中；仅部分相关、泛相关、猜测相关 → 视为不命中。\n" +
                    "4. 只允许返回 0 或 1 个标题：如多条相近，选择与 userQuestion 最贴近的一条；无法判断则不命中。\n" +
                    "5. titleList 可能很长，你必须全量考虑，不得只看前几项。\n" +
                    "6. 输出必须是 **JSON**，且仅输出 JSON，不要任何解释、不要 Markdown、不要代码块。\n\n" +
                    "### 输出JSON格式（固定）\n" +
                    "{\n" +
                    "  \"hit\": 0,\n" +
                    "  \"title\": \"\"\n" +
                    "}\n\n" +
                    "- 如果命中：hit=1，title=命中的标题（必须与 titleList 中某一项完全一致）\n" +
                    "- 如果不命中：hit=0，title=\"\"（空字符串）\n\n" +
                    "### 开始匹配\n" +
                    "userQuestion: " + question.trim() + "\n" +
                    "titleList: " + JSON.toJSONString(titleList);
            
            // 3. 调用DeepSeek API进行语义匹配
            List<DeepSeekUtil.Message> messages = new ArrayList<>();
            messages.add(new DeepSeekUtil.Message("system", systemPrompt));
            
            DeepSeekUtil.DeepSeekResponse deepSeekResponse = deepSeekUtil.chat("deepseek-chat", messages, false);
            
            String aiReply = null;
            if (deepSeekResponse != null && deepSeekResponse.getChoices() != null && !deepSeekResponse.getChoices().isEmpty()) {
                DeepSeekUtil.Choice choice = deepSeekResponse.getChoices().get(0);
                if (choice != null && choice.getMessage() != null) {
                    aiReply = choice.getMessage().getContent();
                }
            }
            
            System.out.println("AI匹配结果: " + aiReply);
            
            // 4. 解析AI返回的JSON
            String matchedTitle = null;
            boolean isHit = false;
            
            if (aiReply != null && !aiReply.trim().isEmpty()) {
                try {
                    // 清理可能的markdown代码块标记
                    String cleanReply = aiReply.trim();
                    if (cleanReply.startsWith("```json")) {
                        cleanReply = cleanReply.substring(7);
                    }
                    if (cleanReply.startsWith("```")) {
                        cleanReply = cleanReply.substring(3);
                    }
                    if (cleanReply.endsWith("```")) {
                        cleanReply = cleanReply.substring(0, cleanReply.length() - 3);
                    }
                    cleanReply = cleanReply.trim();
                    
                    JSONObject jsonResult = JSON.parseObject(cleanReply);
                    Integer hit = jsonResult.getInteger("hit");
                    String title = jsonResult.getString("title");
                    
                    if (hit != null && hit == 1 && title != null && !title.trim().isEmpty()) {
                        isHit = true;
                        matchedTitle = title.trim();
                        System.out.println("匹配到知识标题: " + matchedTitle);
                    }
                } catch (Exception e) {
                    System.err.println("解析AI返回JSON失败: " + e.getMessage());
                    System.err.println("原始返回: " + aiReply);
                }
            }
            
            // 5. 查找匹配的知识内容
            String knowledgeContent = null;
            if (isHit && matchedTitle != null) {
                for (MedicalKnowledge knowledge : knowledgeList) {
                    if (matchedTitle.equals(knowledge.getTitle())) {
                        knowledgeContent = knowledge.getContent();
                        System.out.println("找到匹配知识内容，长度: " + (knowledgeContent != null ? knowledgeContent.length() : 0));
                        break;
                    }
                }
            }
            
            // 6. 创建咨询记录
            ConsultRecord consultRecord = new ConsultRecord();
            consultRecord.setPatientId(patientId);
            consultRecord.setDoctorId(doctorId);
            consultRecord.setQuestion(question.trim());
            consultRecord.setCreateTime(LocalDateTime.now());
            
            // 自动生成咨询编号
            if (consultRecord.getConsultNo() == null || consultRecord.getConsultNo().trim().isEmpty()) {
                String consultNo = generateConsultNo();
                consultRecord.setConsultNo(consultNo);
            }
            
            if (isHit && knowledgeContent != null) {
                // 匹配成功：设置AI回复为知识内容，状态为0（AI已回复）
                consultRecord.setAiReply(knowledgeContent);
                consultRecord.setReplyStatus(0);
                consultRecordService.save(consultRecord);
                
                System.out.println("========== 智能咨询请求完成（匹配成功） ==========");
                // 返回完整的咨询记录对象
                return Result.success(consultRecord);
            } else {
                // 未匹配：不设置AI回复，状态为1（待医生回复）
                consultRecord.setReplyStatus(1);
                consultRecordService.save(consultRecord);
                
                System.out.println("========== 智能咨询请求完成（未匹配） ==========");
                // 返回完整的咨询记录对象
                return Result.success(consultRecord);
            }
            
        } catch (Exception e) {
            System.err.println("智能咨询异常: " + e.getMessage());
            e.printStackTrace();
            return Result.error("智能咨询异常: " + e.getMessage());
        }
    }

    /**
     * 生成咨询编号：CR + yyyyMMdd + 4位序号
     */
    private String generateConsultNo() {
        String dateStr = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 查询当天创建的所有记录
        List<ConsultRecord> allRecords = consultRecordService.list();
        // 过滤出当天的记录（根据consultNo前缀或createTime）
        long todayCount = allRecords.stream()
                .filter(r -> {
                    if (r.getConsultNo() != null && r.getConsultNo().startsWith("CR" + dateStr)) {
                        return true;
                    }
                    // 如果没有consultNo，根据createTime判断
                    if (r.getCreateTime() != null) {
                        String createDateStr = r.getCreateTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
                        return createDateStr.equals(dateStr);
                    }
                    return false;
                })
                .count();
        // 生成序号（从1开始，4位数字，不足补0）
        String sequence = String.format("%04d", todayCount + 1);
        return "CR" + dateStr + sequence;
    }

    /**
     * 智能咨询请求参数
     */
    @Data
    static class SmartConsultRequest {
        /** 用户问题 */
        private String question;
        /** 患者ID */
        private Long patientId;
        /** 医生ID */
        private Long doctorId;
    }

    /**
     * 医生回复请求参数
     */
    @Data
    static class DoctorReplyRequest {
        /** 咨询记录ID */
        private Long id;
        /** 医生回复内容 */
        private String doctorReply;
    }

    /**
     * 登录用户信息（用于JWT token）
     */
    @Data
    static class LoginUser {
        private Long id;
        private String name;
        private String avatar;
        private String introduction;
        private String role;
    }

}
