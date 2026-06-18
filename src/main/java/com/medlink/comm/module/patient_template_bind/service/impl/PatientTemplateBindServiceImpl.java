package com.medlink.comm.module.patient_template_bind.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.medlink.comm.module.patient_template_bind.entity.PatientTemplateBind;
import com.medlink.comm.module.patient_template_bind.mapper.PatientTemplateBindMapper;
import com.medlink.comm.module.patient_template_bind.service.PatientTemplateBindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 患者模版绑定Service实现类
 */
@Service
public class PatientTemplateBindServiceImpl extends ServiceImpl<PatientTemplateBindMapper, PatientTemplateBind> implements PatientTemplateBindService {

    @Autowired
    private PatientTemplateBindMapper patientTemplateBindMapper;

    @Override
    public IPage<PatientTemplateBind> pageQuery(Integer current, Integer size, PatientTemplateBind entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<PatientTemplateBind> records = patientTemplateBindMapper.pageQuery(entity, offset, limit);
        Long total = patientTemplateBindMapper.countQuery(entity);

        Page<PatientTemplateBind> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

    @Override
    public List<PatientTemplateBind> listQuery(PatientTemplateBind entity) {
        return patientTemplateBindMapper.listQuery(entity);
    }

    @Override
    public PatientTemplateBind getById(Long id) {
        return patientTemplateBindMapper.getById(id);
    }

    /**
     * 下拉数据：push_template
     */
    @Override
    public List<SelectVO> listPushTemplate() {
        return patientTemplateBindMapper.listPushTemplate();
    }

    /**
     * 下拉数据：medical_record
     */
    @Override
    public List<SelectVO> listMedicalRecord() {
        return patientTemplateBindMapper.listMedicalRecord();
    }

}
