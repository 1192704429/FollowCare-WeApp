package com.medlink.comm.module.push_template.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.medlink.comm.module.push_template.entity.PushTemplate;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 推送模版管理Service接口
 */
public interface PushTemplateService extends IService<PushTemplate> {

    /**
     * 分页查询
     */
    IPage<PushTemplate> pageQuery(Integer current, Integer size, PushTemplate entity);

    /**
     * 列表查询（不分页）
     */
    List<PushTemplate> listQuery(PushTemplate entity);

    /**
     * 根据ID查询
     */
    PushTemplate getById(Long id);

    /**
     * 下拉数据：sys_user（医生）
     */
    List<SelectVO> listSysDoctor();

}
