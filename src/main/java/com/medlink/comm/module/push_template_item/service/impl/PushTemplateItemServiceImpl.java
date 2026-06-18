package com.medlink.comm.module.push_template_item.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.medlink.comm.module.push_template_item.entity.PushTemplateItem;
import com.medlink.comm.module.push_template_item.mapper.PushTemplateItemMapper;
import com.medlink.comm.module.push_template_item.service.PushTemplateItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 推送模版阶段配置Service实现类
 */
@Service
public class PushTemplateItemServiceImpl extends ServiceImpl<PushTemplateItemMapper, PushTemplateItem> implements PushTemplateItemService {

    @Autowired
    private PushTemplateItemMapper pushTemplateItemMapper;

    @Override
    public IPage<PushTemplateItem> pageQuery(Integer current, Integer size, PushTemplateItem entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<PushTemplateItem> records = pushTemplateItemMapper.pageQuery(entity, offset, limit);
        Long total = pushTemplateItemMapper.countQuery(entity);

        Page<PushTemplateItem> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

    @Override
    public List<PushTemplateItem> listQuery(PushTemplateItem entity) {
        return pushTemplateItemMapper.listQuery(entity);
    }

    @Override
    public PushTemplateItem getById(Long id) {
        return pushTemplateItemMapper.getById(id);
    }

    /**
     * 下拉数据：push_template
     */
    @Override
    public List<SelectVO> listPushTemplate() {
        return pushTemplateItemMapper.listPushTemplate();
    }

}
