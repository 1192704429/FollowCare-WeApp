package com.medlink.comm.module.patient_template_bind.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medlink.comm.module.patient_template_bind.entity.PatientTemplateBind;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 患者模版绑定Mapper接口
 */
@Mapper
public interface PatientTemplateBindMapper extends BaseMapper<PatientTemplateBind> {

    /**
     * 分页查询
     */
    List<PatientTemplateBind> pageQuery(@Param("entity") PatientTemplateBind entity,
                             @Param("offset") Long offset,
                             @Param("limit") Long limit);

    /**
     * 查询总数
     */
    Long countQuery(@Param("entity") PatientTemplateBind entity);

    /**
     * 列表查询（不分页）
     */
    List<PatientTemplateBind> listQuery(@Param("entity") PatientTemplateBind entity);

    /**
     * 根据ID查询
     */
    PatientTemplateBind getById(@Param("id") Long id);

    /**
     * 下拉选项查询
     */
    /**
     * 下拉数据：push_template
     */
    @Select("select template_name as label, id as value from push_template")
    List<SelectVO> listPushTemplate();

    /**
     * 下拉数据：medical_record
     */
    @Select("select record_no as label, id as value from medical_record")
    List<SelectVO> listMedicalRecord();

}
