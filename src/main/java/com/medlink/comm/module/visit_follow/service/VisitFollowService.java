package com.medlink.comm.module.visit_follow.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.medlink.comm.module.visit_follow.entity.VisitFollow;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 患者回访管理Service接口
 */
public interface VisitFollowService extends IService<VisitFollow> {

    /**
     * 分页查询
     */
    IPage<VisitFollow> pageQuery(Integer current, Integer size, VisitFollow entity);

    /**
     * 列表查询（不分页）
     */
    List<VisitFollow> listQuery(VisitFollow entity);

    /**
     * 根据ID查询
     */
    VisitFollow getById(Long id);

    /**
     * 下拉数据：sys_user（医生）
     */
    List<SelectVO> listSysDoctor();

    /**
     * 下拉数据：mini_patient
     */
    List<SelectVO> listMiniPatient();

}
