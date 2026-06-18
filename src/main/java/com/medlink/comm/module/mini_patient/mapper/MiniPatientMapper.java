package com.medlink.comm.module.mini_patient.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medlink.comm.module.mini_patient.entity.MiniPatient;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author wuming
 * @description: 患者管理Mapper接口
 */
@Mapper
public interface MiniPatientMapper extends BaseMapper<MiniPatient> {

    /**
     * 分页查询
     */
    List<MiniPatient> pageQuery(@Param("entity") MiniPatient entity,
                             @Param("offset") Long offset,
                             @Param("limit") Long limit);

    /**
     * 查询总数
     */
    Long countQuery(@Param("entity") MiniPatient entity);

    /**
     * 列表查询（不分页）
     */
    List<MiniPatient> listQuery(@Param("entity") MiniPatient entity);

    /**
     * 根据ID查询
     */
    MiniPatient getById(@Param("id") Long id);

}
