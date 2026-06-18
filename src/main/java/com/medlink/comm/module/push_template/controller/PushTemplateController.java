package com.medlink.comm.module.push_template.controller;

import com.medlink.comm.common.Result;
import com.medlink.comm.module.push_template.entity.PushTemplate;
import com.medlink.comm.module.push_template.service.PushTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import com.medlink.comm.vo.SelectVO;

/**
 * @author wuming
 * @description: 推送模版管理Controller
 */
@RestController
@RequestMapping("/push_template")
public class PushTemplateController {

    @Autowired
    private PushTemplateService pushTemplateService;

    /**
     * 分页查询推送模版管理列表
     */
    @PostMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer current,
                       @RequestParam(defaultValue = "10") Integer size,
                       @RequestBody(required = false) PushTemplate entity) {
        if (entity == null) {
            entity = new PushTemplate();
        }
        return Result.success(pushTemplateService.pageQuery(current, size, entity));
    }

    /**
     * 查询所有推送模版管理列表
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) PushTemplate entity) {
        if (entity == null) {
            entity = new PushTemplate();
        }
        List<PushTemplate> list = pushTemplateService.listQuery(entity);
        return Result.success(list);
    }

    /**
     * 根据ID查询推送模版管理
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        PushTemplate pushTemplate = pushTemplateService.getById(id);
        if (pushTemplate == null) {
            return Result.error("推送模版管理不存在");
        }
        return Result.success(pushTemplate);
    }

    /**
     * 新增推送模版管理
     */
    @PostMapping
    public Result save(@RequestBody PushTemplate pushTemplate) {
        pushTemplate.setCreateTime(LocalDateTime.now());
        boolean success = pushTemplateService.save(pushTemplate);
        if (success) {
            return Result.success("新增成功", pushTemplate);
        }
        return Result.error("新增失败");
    }

    /**
     * 更新推送模版管理
     */
    @PutMapping
    public Result update(@RequestBody PushTemplate pushTemplate) {
        boolean success = pushTemplateService.updateById(pushTemplate);
        if (success) {
            return Result.success("更新成功", pushTemplate);
        }
        return Result.error("更新失败");
    }

    /**
     * 根据ID删除推送模版管理
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = pushTemplateService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 批量删除推送模版管理
     */
    @DeleteMapping("/batch")
    public Result deleteBatch(@RequestBody List<Long> ids) {
        boolean success = pushTemplateService.removeByIds(ids);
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
        List<SelectVO> list = pushTemplateService.listSysDoctor();
        return Result.success(list);
    }

}
