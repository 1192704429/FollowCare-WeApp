package com.medlink.comm.basic.service.impl;

import com.medlink.comm.basic.mapper.EchartsMapper;
import com.medlink.comm.basic.service.EchartsService;
import com.medlink.comm.vo.EchartsDataVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Date;

@Service
public class EchartsServiceImpl implements EchartsService {

    @Autowired
    private EchartsMapper echartsMapper;

    /**
     * 系统用户角色分布统计
     */
    @Override
    public List<EchartsDataVO> countUserByRoleType(Integer roleType) {
        return echartsMapper.countUserByRoleType(roleType);
    }

    /**
     * 患者性别分布统计
     */
    @Override
    public List<EchartsDataVO> countPatientByGender(Integer gender) {
        return echartsMapper.countPatientByGender(gender);
    }

    /**
     * 就诊状态分布统计
     */
    @Override
    public List<EchartsDataVO> countMedicalRecordByStatus(Date startTime, Date endTime, Integer status) {
        return echartsMapper.countMedicalRecordByStatus(startTime, endTime, status);
    }

    /**
     * 推送模版审核状态统计
     */
    @Override
    public List<EchartsDataVO> countPushTemplateByApproveStatus(Integer approveStatus) {
        return echartsMapper.countPushTemplateByApproveStatus(approveStatus);
    }

    /**
     * 消息推送阅读状态统计
     */
    @Override
    public List<EchartsDataVO> countPushRecordByReadStatus(Date startTime, Date endTime, Integer readStatus) {
        return echartsMapper.countPushRecordByReadStatus(startTime, endTime, readStatus);
    }

    /**
     * 咨询回复状态分布统计
     */
    @Override
    public List<EchartsDataVO> countConsultRecordByReplyStatus(Date startTime, Date endTime, Integer replyStatus) {
        return echartsMapper.countConsultRecordByReplyStatus(startTime, endTime, replyStatus);
    }

}
