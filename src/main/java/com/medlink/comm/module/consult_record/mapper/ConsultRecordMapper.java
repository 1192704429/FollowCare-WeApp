package com.medlink.comm.module.consult_record.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medlink.comm.module.consult_record.entity.ConsultRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 咨询问答管理Mapper接口
 */
@Mapper
public interface ConsultRecordMapper extends BaseMapper<ConsultRecord> {

    /**
     * 分页查询
     */
    List<ConsultRecord> pageQuery(@Param("entity") ConsultRecord entity,
                             @Param("offset") Long offset,
                             @Param("limit") Long limit);

    /**
     * 查询总数
     */
    Long countQuery(@Param("entity") ConsultRecord entity);

    /**
     * 列表查询（不分页）
     */
    List<ConsultRecord> listQuery(@Param("entity") ConsultRecord entity);

    /**
     * 根据ID查询
     */
    ConsultRecord getById(@Param("id") Long id);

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

}
