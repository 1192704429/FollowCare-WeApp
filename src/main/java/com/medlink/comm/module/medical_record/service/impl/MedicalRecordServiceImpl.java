package com.medlink.comm.module.medical_record.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.medlink.comm.module.medical_record.entity.MedicalRecord;
import com.medlink.comm.module.medical_record.mapper.MedicalRecordMapper;
import com.medlink.comm.module.medical_record.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 就诊管理Service实现类
 */
@Service
public class MedicalRecordServiceImpl extends ServiceImpl<MedicalRecordMapper, MedicalRecord> implements MedicalRecordService {

    @Autowired
    private MedicalRecordMapper medicalRecordMapper;

    @Override
    public IPage<MedicalRecord> pageQuery(Integer current, Integer size, MedicalRecord entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<MedicalRecord> records = medicalRecordMapper.pageQuery(entity, offset, limit);
        Long total = medicalRecordMapper.countQuery(entity);

        Page<MedicalRecord> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

    @Override
    public List<MedicalRecord> listQuery(MedicalRecord entity) {
        return medicalRecordMapper.listQuery(entity);
    }

    @Override
    public MedicalRecord getById(Long id) {
        return medicalRecordMapper.getById(id);
    }

    /**
     * 下拉数据：sys_user（医生）
     */
    @Override
    public List<SelectVO> listSysDoctor() {
        return medicalRecordMapper.listSysDoctor();
    }

    /**
     * 下拉数据：mini_patient
     */
    @Override
    public List<SelectVO> listMiniPatient() {
        return medicalRecordMapper.listMiniPatient();
    }

    @Override
    public IPage<com.medlink.comm.module.medical_record.vo.PatientGroupVO> pageQueryByPatient(Integer current, Integer size, MedicalRecord entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<com.medlink.comm.module.medical_record.vo.PatientGroupVO> records = medicalRecordMapper.pageQueryByPatient(entity, offset, limit);
        Long total = medicalRecordMapper.countQueryByPatient(entity);

        Page<com.medlink.comm.module.medical_record.vo.PatientGroupVO> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

}
