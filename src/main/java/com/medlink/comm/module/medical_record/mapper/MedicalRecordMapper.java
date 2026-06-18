package com.medlink.comm.module.medical_record.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medlink.comm.module.medical_record.entity.MedicalRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 就诊管理Mapper接口
 */
@Mapper
public interface MedicalRecordMapper extends BaseMapper<MedicalRecord> {

    /**
     * 分页查询
     */
    List<MedicalRecord> pageQuery(@Param("entity") MedicalRecord entity,
                             @Param("offset") Long offset,
                             @Param("limit") Long limit);

    /**
     * 查询总数
     */
    Long countQuery(@Param("entity") MedicalRecord entity);

    /**
     * 列表查询（不分页）
     */
    List<MedicalRecord> listQuery(@Param("entity") MedicalRecord entity);

    /**
     * 根据ID查询
     */
    MedicalRecord getById(@Param("id") Long id);

    /**
     * 下拉选项查询
     */
    /**
     * 下拉数据：sys_user（医生）
     */
    @Select("select real_name as label, id as value from sys_user where role_type = '1' and status = 1")
    List<SelectVO> listSysDoctor();

    /**
     * 下拉数据：mini_patient
     */
    @Select("select real_name as label, id as value from mini_patient")
    List<SelectVO> listMiniPatient();

    /**
     * 按患者分组分页查询
     */
    List<com.medlink.comm.module.medical_record.vo.PatientGroupVO> pageQueryByPatient(@Param("entity") MedicalRecord entity,
                                                                                        @Param("offset") Long offset,
                                                                                        @Param("limit") Long limit);

    /**
     * 按患者分组查询总数
     */
    Long countQueryByPatient(@Param("entity") MedicalRecord entity);

}
