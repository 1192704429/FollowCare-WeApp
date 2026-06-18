package com.medlink.comm.module.patient_template_bind.controller;

import com.medlink.comm.common.Result;
import com.medlink.comm.module.patient_template_bind.entity.PatientTemplateBind;
import com.medlink.comm.module.patient_template_bind.service.PatientTemplateBindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import com.medlink.comm.vo.SelectVO;

/**
 * @author wuming
 * @description: 患者模版绑定Controller
 */
@RestController
@RequestMapping("/patient_template_bind")
public class PatientTemplateBindController {

    @Autowired
    private PatientTemplateBindService patientTemplateBindService;

    /**
     * 分页查询患者模版绑定列表
     */
    @PostMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer current,
                       @RequestParam(defaultValue = "10") Integer size,
                       @RequestBody(required = false) PatientTemplateBind entity) {
        if (entity == null) {
            entity = new PatientTemplateBind();
        }
        return Result.success(patientTemplateBindService.pageQuery(current, size, entity));
    }

    /**
     * 查询所有患者模版绑定列表
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) PatientTemplateBind entity) {
        if (entity == null) {
            entity = new PatientTemplateBind();
        }
        List<PatientTemplateBind> list = patientTemplateBindService.listQuery(entity);
        return Result.success(list);
    }

    /**
     * 根据ID查询患者模版绑定
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        PatientTemplateBind patientTemplateBind = patientTemplateBindService.getById(id);
        if (patientTemplateBind == null) {
            return Result.error("患者模版绑定不存在");
        }
        return Result.success(patientTemplateBind);
    }

    /**
     * 新增患者模版绑定
     */
    @PostMapping
    public Result save(@RequestBody PatientTemplateBind patientTemplateBind) {
        patientTemplateBind.setCreateTime(LocalDateTime.now());
        if (patientTemplateBind.getBindNo() == null || patientTemplateBind.getBindNo().trim().isEmpty()) {
            patientTemplateBind.setBindNo(generateBindNo());
        }
        boolean success = patientTemplateBindService.save(patientTemplateBind);
        if (success) {
            return Result.success("新增成功", patientTemplateBind);
        }
        return Result.error("新增失败");
    }

    /**
     * 更新患者模版绑定
     */
    @PutMapping
    public Result update(@RequestBody PatientTemplateBind patientTemplateBind) {
        boolean success = patientTemplateBindService.updateById(patientTemplateBind);
        if (success) {
            return Result.success("更新成功", patientTemplateBind);
        }
        return Result.error("更新失败");
    }

    /**
     * 根据ID删除患者模版绑定
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = patientTemplateBindService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 批量删除患者模版绑定
     */
    @DeleteMapping("/batch")
    public Result deleteBatch(@RequestBody List<Long> ids) {
        boolean success = patientTemplateBindService.removeByIds(ids);
        if (success) {
            return Result.success("批量删除成功");
        }
        return Result.error("批量删除失败");
    }

    /**
     * 下拉数据接口：push_template
     */
    @GetMapping("/select/listPushTemplate")
    public Result listPushTemplate() {
        List<SelectVO> list = patientTemplateBindService.listPushTemplate();
        return Result.success(list);
    }

    /**
     * 下拉数据接口：medical_record
     */
    @GetMapping("/select/listMedicalRecord")
    public Result listMedicalRecord() {
        List<SelectVO> list = patientTemplateBindService.listMedicalRecord();
        return Result.success(list);
    }

    /**
     * 生成绑定编号：PTB + yyyyMMdd + 4位当日序号
     */
    private String generateBindNo() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        List<PatientTemplateBind> allRecords = patientTemplateBindService.listQuery(new PatientTemplateBind());
        long todayCount = allRecords.stream()
                .filter(r -> {
                    if (r.getBindNo() != null && r.getBindNo().startsWith("PTB" + dateStr)) {
                        return true;
                    }
                    if (r.getCreateTime() != null) {
                        String createDateStr = r.getCreateTime().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
                        return createDateStr.equals(dateStr);
                    }
                    return false;
                })
                .count();
        String sequence = String.format("%04d", todayCount + 1);
        return "PTB" + dateStr + sequence;
    }

}
