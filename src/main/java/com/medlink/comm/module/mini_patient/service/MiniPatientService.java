package com.medlink.comm.module.mini_patient.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.medlink.comm.module.mini_patient.entity.MiniPatient;

import java.util.List;

/**
 * @author wuming
 * @description: 患者管理Service接口
 */
public interface MiniPatientService extends IService<MiniPatient> {

    /**
     * 分页查询
     */
    IPage<MiniPatient> pageQuery(Integer current, Integer size, MiniPatient entity);

    /**
     * 列表查询（不分页）
     */
    List<MiniPatient> listQuery(MiniPatient entity);

    /**
     * 根据ID查询
     */
    MiniPatient getById(Long id);

}
