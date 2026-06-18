package com.medlink.comm.module.patient_template_bind.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.medlink.comm.module.patient_template_bind.entity.PatientTemplateBind;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 患者模版绑定Service接口
 */
public interface PatientTemplateBindService extends IService<PatientTemplateBind> {

    /**
     * 分页查询
     */
    IPage<PatientTemplateBind> pageQuery(Integer current, Integer size, PatientTemplateBind entity);

    /**
     * 列表查询（不分页）
     */
    List<PatientTemplateBind> listQuery(PatientTemplateBind entity);

    /**
     * 根据ID查询
     */
    PatientTemplateBind getById(Long id);

    /**
     * 下拉数据：push_template
     */
    List<SelectVO> listPushTemplate();

    /**
     * 下拉数据：medical_record
     */
    List<SelectVO> listMedicalRecord();

}
