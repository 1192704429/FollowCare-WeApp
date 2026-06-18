package com.medlink.comm.module.push_template.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medlink.comm.module.push_template.entity.PushTemplate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 推送模版管理Mapper接口
 */
@Mapper
public interface PushTemplateMapper extends BaseMapper<PushTemplate> {

    /**
     * 分页查询
     */
    List<PushTemplate> pageQuery(@Param("entity") PushTemplate entity,
                             @Param("offset") Long offset,
                             @Param("limit") Long limit);

    /**
     * 查询总数
     */
    Long countQuery(@Param("entity") PushTemplate entity);

    /**
     * 列表查询（不分页）
     */
    List<PushTemplate> listQuery(@Param("entity") PushTemplate entity);

    /**
     * 根据ID查询
     */
    PushTemplate getById(@Param("id") Long id);

    /**
     * 下拉选项查询
     */
    /**
     * 下拉数据：sys_user（医生）
     */
    @Select("select real_name as label, id as value from sys_user where role_type = '1' and status = 1")
    List<SelectVO> listSysDoctor();

}
