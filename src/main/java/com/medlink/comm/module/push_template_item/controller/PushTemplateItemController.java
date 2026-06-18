package com.medlink.comm.module.push_template_item.controller;

import com.medlink.comm.common.Result;
import com.medlink.comm.module.push_template_item.entity.PushTemplateItem;
import com.medlink.comm.module.push_template_item.service.PushTemplateItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import com.medlink.comm.vo.SelectVO;

/**
 * @author wuming
 * @description: 推送模版阶段配置Controller
 */
@RestController
@RequestMapping("/push_template_item")
public class PushTemplateItemController {

    @Autowired
    private PushTemplateItemService pushTemplateItemService;

    /**
     * 分页查询推送模版阶段配置列表
     */
    @PostMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer current,
                       @RequestParam(defaultValue = "10") Integer size,
                       @RequestBody(required = false) PushTemplateItem entity) {
        if (entity == null) {
            entity = new PushTemplateItem();
        }
        return Result.success(pushTemplateItemService.pageQuery(current, size, entity));
    }

    /**
     * 查询所有推送模版阶段配置列表
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) PushTemplateItem entity) {
        if (entity == null) {
            entity = new PushTemplateItem();
        }
        List<PushTemplateItem> list = pushTemplateItemService.listQuery(entity);
        return Result.success(list);
    }

    /**
     * 根据ID查询推送模版阶段配置
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        PushTemplateItem pushTemplateItem = pushTemplateItemService.getById(id);
        if (pushTemplateItem == null) {
            return Result.error("推送模版阶段配置不存在");
        }
        return Result.success(pushTemplateItem);
    }

    /**
     * 新增推送模版阶段配置
     */
    @PostMapping
    public Result save(@RequestBody PushTemplateItem pushTemplateItem) {
        pushTemplateItem.setCreateTime(LocalDateTime.now());
        boolean success = pushTemplateItemService.save(pushTemplateItem);
        if (success) {
            return Result.success("新增成功", pushTemplateItem);
        }
        return Result.error("新增失败");
    }

    /**
     * 更新推送模版阶段配置
     */
    @PutMapping
    public Result update(@RequestBody PushTemplateItem pushTemplateItem) {
        boolean success = pushTemplateItemService.updateById(pushTemplateItem);
        if (success) {
            return Result.success("更新成功", pushTemplateItem);
        }
        return Result.error("更新失败");
    }

    /**
     * 根据ID删除推送模版阶段配置
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = pushTemplateItemService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 批量删除推送模版阶段配置
     */
    @DeleteMapping("/batch")
    public Result deleteBatch(@RequestBody List<Long> ids) {
        boolean success = pushTemplateItemService.removeByIds(ids);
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
        List<SelectVO> list = pushTemplateItemService.listPushTemplate();
        return Result.success(list);
    }

}
