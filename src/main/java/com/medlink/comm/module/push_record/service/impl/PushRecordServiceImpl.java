package com.medlink.comm.module.push_record.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.medlink.comm.module.push_record.entity.PushRecord;
import com.medlink.comm.module.push_record.mapper.PushRecordMapper;
import com.medlink.comm.module.push_record.service.PushRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 消息推送记录Service实现类
 */
@Service
public class PushRecordServiceImpl extends ServiceImpl<PushRecordMapper, PushRecord> implements PushRecordService {

    @Autowired
    private PushRecordMapper pushRecordMapper;

    @Override
    public IPage<PushRecord> pageQuery(Integer current, Integer size, PushRecord entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<PushRecord> records = pushRecordMapper.pageQuery(entity, offset, limit);
        Long total = pushRecordMapper.countQuery(entity);

        Page<PushRecord> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

    @Override
    public List<PushRecord> listQuery(PushRecord entity) {
        return pushRecordMapper.listQuery(entity);
    }

    @Override
    public PushRecord getById(Long id) {
        return pushRecordMapper.getById(id);
    }

    /**
     * 下拉数据：patient_template_bind
     */
    @Override
    public List<SelectVO> listPatientTemplateBind() {
        return pushRecordMapper.listPatientTemplateBind();
    }

    /**
     * 下拉数据：mini_patient
     */
    @Override
    public List<SelectVO> listMiniPatient() {
        return pushRecordMapper.listMiniPatient();
    }

}
