package com.medlink.comm.module.medical_knowledge.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medlink.comm.module.medical_knowledge.entity.MedicalKnowledge;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 医疗知识管理Mapper接口
 */
@Mapper
public interface MedicalKnowledgeMapper extends BaseMapper<MedicalKnowledge> {

    /**
     * 分页查询
     */
    List<MedicalKnowledge> pageQuery(@Param("entity") MedicalKnowledge entity,
                             @Param("offset") Long offset,
                             @Param("limit") Long limit);

    /**
     * 查询总数
     */
    Long countQuery(@Param("entity") MedicalKnowledge entity);

    /**
     * 列表查询（不分页）
     */
    List<MedicalKnowledge> listQuery(@Param("entity") MedicalKnowledge entity);

    /**
     * 根据ID查询
     */
    MedicalKnowledge getById(@Param("id") Long id);

    /**
     * 下拉选项查询
     */
    /**
     * 下拉数据：sys_user（医生）
     */
    @Select("select real_name as label, id as value from sys_user where role_type = '1' and status = 1")
    List<SelectVO> listSysDoctor();

}
