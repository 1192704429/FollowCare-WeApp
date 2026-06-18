package com.medlink.comm.module.consult_record.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.medlink.comm.module.consult_record.entity.ConsultRecord;
import com.medlink.comm.module.consult_record.mapper.ConsultRecordMapper;
import com.medlink.comm.module.consult_record.service.ConsultRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 咨询问答管理Service实现类
 */
@Service
public class ConsultRecordServiceImpl extends ServiceImpl<ConsultRecordMapper, ConsultRecord> implements ConsultRecordService {

    @Autowired
    private ConsultRecordMapper consultRecordMapper;

    @Override
    public IPage<ConsultRecord> pageQuery(Integer current, Integer size, ConsultRecord entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<ConsultRecord> records = consultRecordMapper.pageQuery(entity, offset, limit);
        Long total = consultRecordMapper.countQuery(entity);

        Page<ConsultRecord> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

    @Override
    public List<ConsultRecord> listQuery(ConsultRecord entity) {
        return consultRecordMapper.listQuery(entity);
    }

    @Override
    public ConsultRecord getById(Long id) {
        return consultRecordMapper.getById(id);
    }

    /**
     * 下拉数据：sys_user（医生）
     */
    @Override
    public List<SelectVO> listSysDoctor() {
        return consultRecordMapper.listSysDoctor();
    }

    /**
     * 下拉数据：mini_patient
     */
    @Override
    public List<SelectVO> listMiniPatient() {
        return consultRecordMapper.listMiniPatient();
    }

}
