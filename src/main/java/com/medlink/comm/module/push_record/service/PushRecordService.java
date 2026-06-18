package com.medlink.comm.module.push_record.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.medlink.comm.module.push_record.entity.PushRecord;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 消息推送记录Service接口
 */
public interface PushRecordService extends IService<PushRecord> {

    /**
     * 分页查询
     */
    IPage<PushRecord> pageQuery(Integer current, Integer size, PushRecord entity);

    /**
     * 列表查询（不分页）
     */
    List<PushRecord> listQuery(PushRecord entity);

    /**
     * 根据ID查询
     */
    PushRecord getById(Long id);

    /**
     * 下拉数据：patient_template_bind
     */
    List<SelectVO> listPatientTemplateBind();

    /**
     * 下拉数据：mini_patient
     */
    List<SelectVO> listMiniPatient();

}
