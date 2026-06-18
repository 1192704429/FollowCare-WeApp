package com.medlink.comm.module.push_template.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.medlink.comm.module.push_template.entity.PushTemplate;
import com.medlink.comm.module.push_template.mapper.PushTemplateMapper;
import com.medlink.comm.module.push_template.service.PushTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 推送模版管理Service实现类
 */
@Service
public class PushTemplateServiceImpl extends ServiceImpl<PushTemplateMapper, PushTemplate> implements PushTemplateService {

    @Autowired
    private PushTemplateMapper pushTemplateMapper;

    @Override
    public IPage<PushTemplate> pageQuery(Integer current, Integer size, PushTemplate entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<PushTemplate> records = pushTemplateMapper.pageQuery(entity, offset, limit);
        Long total = pushTemplateMapper.countQuery(entity);

        Page<PushTemplate> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

    @Override
    public List<PushTemplate> listQuery(PushTemplate entity) {
        return pushTemplateMapper.listQuery(entity);
    }

    @Override
    public PushTemplate getById(Long id) {
        return pushTemplateMapper.getById(id);
    }

    /**
     * 下拉数据：sys_user（医生）
     */
    @Override
    public List<SelectVO> listSysDoctor() {
        return pushTemplateMapper.listSysDoctor();
    }

}
