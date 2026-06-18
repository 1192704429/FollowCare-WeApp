package com.medlink.comm.module.push_record.controller;

import com.medlink.comm.common.Result;
import com.medlink.comm.module.push_record.entity.PushRecord;
import com.medlink.comm.module.push_record.service.PushRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import com.medlink.comm.vo.SelectVO;

/**
 * @author wuming
 * @description: 消息推送记录Controller
 */
@RestController
@RequestMapping("/push_record")
public class PushRecordController {

    @Autowired
    private PushRecordService pushRecordService;

    /**
     * 分页查询消息推送记录列表
     */
    @PostMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer current,
                       @RequestParam(defaultValue = "10") Integer size,
                       @RequestBody(required = false) PushRecord entity) {
        if (entity == null) {
            entity = new PushRecord();
        }
        return Result.success(pushRecordService.pageQuery(current, size, entity));
    }

    /**
     * 查询所有消息推送记录列表
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) PushRecord entity) {
        if (entity == null) {
            entity = new PushRecord();
        }
        List<PushRecord> list = pushRecordService.listQuery(entity);
        return Result.success(list);
    }

    /**
     * 根据ID查询消息推送记录
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        PushRecord pushRecord = pushRecordService.getById(id);
        if (pushRecord == null) {
            return Result.error("消息推送记录不存在");
        }
        return Result.success(pushRecord);
    }

    /**
     * 新增消息推送记录
     */
    @PostMapping
    public Result save(@RequestBody PushRecord pushRecord) {
        pushRecord.setCreateTime(LocalDateTime.now());
        boolean success = pushRecordService.save(pushRecord);
        if (success) {
            return Result.success("新增成功", pushRecord);
        }
        return Result.error("新增失败");
    }

    /**
     * 更新消息推送记录
     */
    @PutMapping
    public Result update(@RequestBody PushRecord pushRecord) {
        boolean success = pushRecordService.updateById(pushRecord);
        if (success) {
            return Result.success("更新成功", pushRecord);
        }
        return Result.error("更新失败");
    }

    /**
     * 根据ID删除消息推送记录
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = pushRecordService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 批量删除消息推送记录
     */
    @DeleteMapping("/batch")
    public Result deleteBatch(@RequestBody List<Long> ids) {
        boolean success = pushRecordService.removeByIds(ids);
        if (success) {
            return Result.success("批量删除成功");
        }
        return Result.error("批量删除失败");
    }

    /**
     * 下拉数据接口：patient_template_bind
     */
    @GetMapping("/select/listPatientTemplateBind")
    public Result listPatientTemplateBind() {
        List<SelectVO> list = pushRecordService.listPatientTemplateBind();
        return Result.success(list);
    }

    /**
     * 下拉数据接口：mini_patient
     */
    @GetMapping("/select/listMiniPatient")
    public Result listMiniPatient() {
        List<SelectVO> list = pushRecordService.listMiniPatient();
        return Result.success(list);
    }

}
