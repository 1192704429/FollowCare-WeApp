package com.medlink.comm.module.medical_knowledge.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.medlink.comm.module.medical_knowledge.entity.MedicalKnowledge;
import com.medlink.comm.module.medical_knowledge.mapper.MedicalKnowledgeMapper;
import com.medlink.comm.module.medical_knowledge.service.MedicalKnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 医疗知识管理Service实现类
 */
@Service
public class MedicalKnowledgeServiceImpl extends ServiceImpl<MedicalKnowledgeMapper, MedicalKnowledge> implements MedicalKnowledgeService {

    @Autowired
    private MedicalKnowledgeMapper medicalKnowledgeMapper;

    @Override
    public IPage<MedicalKnowledge> pageQuery(Integer current, Integer size, MedicalKnowledge entity) {
        Long offset = (long) (current - 1) * size;
        Long limit = (long) size;
        List<MedicalKnowledge> records = medicalKnowledgeMapper.pageQuery(entity, offset, limit);
        Long total = medicalKnowledgeMapper.countQuery(entity);

        Page<MedicalKnowledge> page = new Page<>(current, size);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

    @Override
    public List<MedicalKnowledge> listQuery(MedicalKnowledge entity) {
        return medicalKnowledgeMapper.listQuery(entity);
    }

    @Override
    public MedicalKnowledge getById(Long id) {
        return medicalKnowledgeMapper.getById(id);
    }

    /**
     * 下拉数据：sys_user（医生）
     */
    @Override
    public List<SelectVO> listSysDoctor() {
        return medicalKnowledgeMapper.listSysDoctor();
    }

}
