package com.medlink.comm.module.consult_record.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.medlink.comm.module.consult_record.entity.ConsultRecord;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 咨询问答管理Service接口
 */
public interface ConsultRecordService extends IService<ConsultRecord> {

    /**
     * 分页查询
     */
    IPage<ConsultRecord> pageQuery(Integer current, Integer size, ConsultRecord entity);

    /**
     * 列表查询（不分页）
     */
    List<ConsultRecord> listQuery(ConsultRecord entity);

    /**
     * 根据ID查询
     */
    ConsultRecord getById(Long id);

    /**
     * 下拉数据：sys_user（医生）
     */
    List<SelectVO> listSysDoctor();

    /**
     * 下拉数据：mini_patient
     */
    List<SelectVO> listMiniPatient();

}
