package com.medlink.comm.basic.service;

import com.medlink.comm.vo.EchartsDataVO;

import java.util.List;
import java.util.Date;

public interface EchartsService {

    /**
     * 系统用户角色分布统计
     */
    List<EchartsDataVO> countUserByRoleType(Integer roleType);

    /**
     * 患者性别分布统计
     */
    List<EchartsDataVO> countPatientByGender(Integer gender);

    /**
     * 就诊状态分布统计
     */
    List<EchartsDataVO> countMedicalRecordByStatus(Date startTime, Date endTime, Integer status);

    /**
     * 推送模版审核状态统计
     */
    List<EchartsDataVO> countPushTemplateByApproveStatus(Integer approveStatus);

    /**
     * 消息推送阅读状态统计
     */
    List<EchartsDataVO> countPushRecordByReadStatus(Date startTime, Date endTime, Integer readStatus);

    /**
     * 咨询回复状态分布统计
     */
    List<EchartsDataVO> countConsultRecordByReplyStatus(Date startTime, Date endTime, Integer replyStatus);

}
