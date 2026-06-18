package com.medlink.comm.module.medical_record.controller;

import com.medlink.comm.common.Result;
import com.medlink.comm.module.medical_record.entity.MedicalRecord;
import com.medlink.comm.module.medical_record.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import com.medlink.comm.vo.SelectVO;
import com.medlink.comm.util.JwtUtil;
import lombok.Data;

/**
 * @author wuming
 * @description: 就诊管理Controller
 */
@RestController
@RequestMapping("/medical_record")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @Autowired
    private JwtUtil<LoginUser> jwtUtil;

    /**
     * 分页查询就诊管理列表
     */
    @PostMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer current,
                       @RequestParam(defaultValue = "10") Integer size,
                       @RequestBody(required = false) MedicalRecord entity) {
        if (entity == null) {
            entity = new MedicalRecord();
        }
        return Result.success(medicalRecordService.pageQuery(current, size, entity));
    }

    /**
     * 查询所有就诊管理列表
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) MedicalRecord entity) {
        if (entity == null) {
            entity = new MedicalRecord();
        }
        List<MedicalRecord> list = medicalRecordService.listQuery(entity);
        return Result.success(list);
    }

    /**
     * 根据ID查询就诊管理
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        MedicalRecord medicalRecord = medicalRecordService.getById(id);
        if (medicalRecord == null) {
            return Result.error("就诊管理不存在");
        }
        return Result.success(medicalRecord);
    }

    /**
     * 新增就诊管理
     */
    @PostMapping
    public Result save(@RequestBody MedicalRecord medicalRecord) {
        medicalRecord.setCreateTime(LocalDateTime.now());
        // 如果就诊编号为空，自动生成
        if (medicalRecord.getRecordNo() == null || medicalRecord.getRecordNo().trim().isEmpty()) {
            String recordNo = generateRecordNo();
            medicalRecord.setRecordNo(recordNo);
        }
        boolean success = medicalRecordService.save(medicalRecord);
        if (success) {
            return Result.success("新增成功", medicalRecord);
        }
        return Result.error("新增失败");
    }

    /**
     * 生成就诊编号：MR + yyyyMMdd + 4位序号
     */
    private String generateRecordNo() {
        String dateStr = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 查询当天创建的所有记录
        List<MedicalRecord> allRecords = medicalRecordService.list();
        // 过滤出当天的记录（根据recordNo前缀或createTime）
        long todayCount = allRecords.stream()
                .filter(r -> {
                    if (r.getRecordNo() != null && r.getRecordNo().startsWith("MR" + dateStr)) {
                        return true;
                    }
                    // 如果没有recordNo，根据createTime判断
                    if (r.getCreateTime() != null) {
                        String createDateStr = r.getCreateTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
                        return createDateStr.equals(dateStr);
                    }
                    return false;
                })
                .count();
        // 生成序号（从1开始，4位数字，不足补0）
        String sequence = String.format("%04d", todayCount + 1);
        return "MR" + dateStr + sequence;
    }

    /**
     * 更新就诊管理
     */
    @PutMapping
    public Result update(@RequestBody MedicalRecord medicalRecord) {
        boolean success = medicalRecordService.updateById(medicalRecord);
        if (success) {
            return Result.success("更新成功", medicalRecord);
        }
        return Result.error("更新失败");
    }

    /**
     * 根据ID删除就诊管理
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = medicalRecordService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 批量删除就诊管理
     */
    @DeleteMapping("/batch")
    public Result deleteBatch(@RequestBody List<Long> ids) {
        boolean success = medicalRecordService.removeByIds(ids);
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
        List<SelectVO> list = medicalRecordService.listSysDoctor();
        return Result.success(list);
    }

    /**
     * 下拉数据接口：mini_patient
     */
    @GetMapping("/select/listMiniPatient")
    public Result listMiniPatient() {
        List<SelectVO> list = medicalRecordService.listMiniPatient();
        return Result.success(list);
    }

    /**
     * 按患者分组分页查询就诊管理列表
     */
    @PostMapping("/pageByPatient")
    public Result pageByPatient(@RequestParam(defaultValue = "1") Integer current,
                                @RequestParam(defaultValue = "10") Integer size,
                                @RequestBody(required = false) MedicalRecord entity,
                                @RequestHeader("Authorization") String token) {
        if (entity == null) {
            entity = new MedicalRecord();
        }
        // 从token中获取当前登录医生ID并设置
        try {
            // 处理 Bearer 前缀
            String actualToken = token;
            if (token != null && token.startsWith("Bearer ")) {
                actualToken = token.substring(7);
            }
            LoginUser loginUser = jwtUtil.parseToken(actualToken, LoginUser.class);
            if (loginUser != null && loginUser.getId() != null) {
                entity.setDoctorId(loginUser.getId());
            }
        } catch (Exception e) {
            // token解析失败，忽略
        }
        return Result.success(medicalRecordService.pageQueryByPatient(current, size, entity));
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
