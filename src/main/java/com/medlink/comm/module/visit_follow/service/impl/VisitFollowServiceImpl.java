package com.medlink.comm.module.visit_follow.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.medlink.comm.module.visit_follow.entity.VisitFollow;
import com.medlink.comm.module.visit_follow.mapper.VisitFollowMapper;
import com.medlink.comm.module.visit_follow.service.VisitFollowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 患者回访管理Service实现类
 */
@Service
public class VisitFollowServiceImpl extends ServiceImpl<VisitFollowMapper, VisitFollow> implements VisitFollowService {

    @Autowired
    private VisitFollowMapper visitFollowMapper;

    @Override
    public IPage<VisitFollow> pageQuery(Integer current, Integer size, VisitFollow entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<VisitFollow> records = visitFollowMapper.pageQuery(entity, offset, limit);
        Long total = visitFollowMapper.countQuery(entity);

        Page<VisitFollow> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

    @Override
    public List<VisitFollow> listQuery(VisitFollow entity) {
        return visitFollowMapper.listQuery(entity);
    }

    @Override
    public VisitFollow getById(Long id) {
        return visitFollowMapper.getById(id);
    }

    /**
     * 下拉数据：sys_user（医生）
     */
    @Override
    public List<SelectVO> listSysDoctor() {
        return visitFollowMapper.listSysDoctor();
    }

    /**
     * 下拉数据：mini_patient
     */
    @Override
    public List<SelectVO> listMiniPatient() {
        return visitFollowMapper.listMiniPatient();
    }

}
