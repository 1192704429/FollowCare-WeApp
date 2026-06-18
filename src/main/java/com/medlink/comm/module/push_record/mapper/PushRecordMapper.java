package com.medlink.comm.module.push_record.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medlink.comm.module.push_record.entity.PushRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 消息推送记录Mapper接口
 */
@Mapper
public interface PushRecordMapper extends BaseMapper<PushRecord> {

    /**
     * 分页查询
     */
    List<PushRecord> pageQuery(@Param("entity") PushRecord entity,
                             @Param("offset") Long offset,
                             @Param("limit") Long limit);

    /**
     * 查询总数
     */
    Long countQuery(@Param("entity") PushRecord entity);

    /**
     * 列表查询（不分页）
     */
    List<PushRecord> listQuery(@Param("entity") PushRecord entity);

    /**
     * 根据ID查询
     */
    PushRecord getById(@Param("id") Long id);

    /**
     * 下拉选项查询
     */
    /**
     * 下拉数据：patient_template_bind
     */
    @Select("select bind_no as label, id as value from patient_template_bind")
    List<SelectVO> listPatientTemplateBind();

    /**
     * 下拉数据：mini_patient
     */
    @Select("select real_name as label, id as value from mini_patient")
    List<SelectVO> listMiniPatient();

}
