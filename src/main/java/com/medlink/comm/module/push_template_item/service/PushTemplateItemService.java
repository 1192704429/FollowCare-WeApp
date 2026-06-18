package com.medlink.comm.module.push_template_item.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.medlink.comm.module.push_template_item.entity.PushTemplateItem;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 推送模版阶段配置Service接口
 */
public interface PushTemplateItemService extends IService<PushTemplateItem> {

    /**
     * 分页查询
     */
    IPage<PushTemplateItem> pageQuery(Integer current, Integer size, PushTemplateItem entity);

    /**
     * 列表查询（不分页）
     */
    List<PushTemplateItem> listQuery(PushTemplateItem entity);

    /**
     * 根据ID查询
     */
    PushTemplateItem getById(Long id);

    /**
     * 下拉数据：push_template
     */
    List<SelectVO> listPushTemplate();

}
