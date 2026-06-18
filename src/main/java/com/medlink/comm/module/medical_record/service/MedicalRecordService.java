package com.medlink.comm.module.medical_record.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.medlink.comm.module.medical_record.entity.MedicalRecord;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 就诊管理Service接口
 */
public interface MedicalRecordService extends IService<MedicalRecord> {

    /**
     * 分页查询
     */
    IPage<MedicalRecord> pageQuery(Integer current, Integer size, MedicalRecord entity);

    /**
     * 列表查询（不分页）
     */
    List<MedicalRecord> listQuery(MedicalRecord entity);

    /**
     * 根据ID查询
     */
    MedicalRecord getById(Long id);

    /**
     * 下拉数据：sys_user（医生）
     */
    List<SelectVO> listSysDoctor();

    /**
     * 下拉数据：mini_patient
     */
    List<SelectVO> listMiniPatient();

    /**
     * 按患者分组分页查询
     */
    com.baomidou.mybatisplus.core.metadata.IPage<com.medlink.comm.module.medical_record.vo.PatientGroupVO> pageQueryByPatient(Integer current, Integer size, MedicalRecord entity);

}
