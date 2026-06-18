package com.medlink.comm.module.push_template_item.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medlink.comm.module.push_template_item.entity.PushTemplateItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 推送模版阶段配置Mapper接口
 */
@Mapper
public interface PushTemplateItemMapper extends BaseMapper<PushTemplateItem> {

    /**
     * 分页查询
     */
    List<PushTemplateItem> pageQuery(@Param("entity") PushTemplateItem entity,
                             @Param("offset") Long offset,
                             @Param("limit") Long limit);

    /**
     * 查询总数
     */
    Long countQuery(@Param("entity") PushTemplateItem entity);

    /**
     * 列表查询（不分页）
     */
    List<PushTemplateItem> listQuery(@Param("entity") PushTemplateItem entity);

    /**
     * 根据ID查询
     */
    PushTemplateItem getById(@Param("id") Long id);

    /**
     * 下拉选项查询
     */
    /**
     * 下拉数据：push_template
     */
    @Select("select template_name as label, id as value from push_template")
    List<SelectVO> listPushTemplate();

}
