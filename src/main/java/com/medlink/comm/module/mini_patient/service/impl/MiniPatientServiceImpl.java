package com.medlink.comm.module.mini_patient.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.medlink.comm.module.mini_patient.entity.MiniPatient;
import com.medlink.comm.module.mini_patient.mapper.MiniPatientMapper;
import com.medlink.comm.module.mini_patient.service.MiniPatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author wuming
 * @description: 患者管理Service实现类
 */
@Service
public class MiniPatientServiceImpl extends ServiceImpl<MiniPatientMapper, MiniPatient> implements MiniPatientService {

    @Autowired
    private MiniPatientMapper miniPatientMapper;

    @Override
    public IPage<MiniPatient> pageQuery(Integer current, Integer size, MiniPatient entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<MiniPatient> records = miniPatientMapper.pageQuery(entity, offset, limit);
        Long total = miniPatientMapper.countQuery(entity);

        Page<MiniPatient> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

    @Override
    public List<MiniPatient> listQuery(MiniPatient entity) {
        return miniPatientMapper.listQuery(entity);
    }

    @Override
    public MiniPatient getById(Long id) {
        return miniPatientMapper.getById(id);
    }

}
