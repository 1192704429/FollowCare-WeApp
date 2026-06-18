package com.medlink.comm.module.visit_follow.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medlink.comm.module.visit_follow.entity.VisitFollow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 患者回访管理Mapper接口
 */
@Mapper
public interface VisitFollowMapper extends BaseMapper<VisitFollow> {

    /**
     * 分页查询
     */
    List<VisitFollow> pageQuery(@Param("entity") VisitFollow entity,
                             @Param("offset") Long offset,
                             @Param("limit") Long limit);

    /**
     * 查询总数
     */
    Long countQuery(@Param("entity") VisitFollow entity);

    /**
     * 列表查询（不分页）
     */
    List<VisitFollow> listQuery(@Param("entity") VisitFollow entity);

    /**
     * 根据ID查询
     */
    VisitFollow getById(@Param("id") Long id);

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
