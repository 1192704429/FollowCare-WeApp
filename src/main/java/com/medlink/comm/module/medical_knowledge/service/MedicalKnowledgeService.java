package com.medlink.comm.module.medical_knowledge.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.medlink.comm.module.medical_knowledge.entity.MedicalKnowledge;
import com.medlink.comm.vo.SelectVO;

import java.util.List;

/**
 * @author wuming
 * @description: 医疗知识管理Service接口
 */
public interface MedicalKnowledgeService extends IService<MedicalKnowledge> {

    /**
     * 分页查询
     */
    IPage<MedicalKnowledge> pageQuery(Integer current, Integer size, MedicalKnowledge entity);

    /**
     * 列表查询（不分页）
     */
    List<MedicalKnowledge> listQuery(MedicalKnowledge entity);

    /**
     * 根据ID查询
     */
    MedicalKnowledge getById(Long id);

    /**
     * 下拉数据：sys_user（医生）
     */
    List<SelectVO> listSysDoctor();

}
