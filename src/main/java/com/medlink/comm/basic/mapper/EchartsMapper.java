package com.medlink.comm.basic.mapper;

import com.medlink.comm.vo.EchartsDataVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Date;

@Mapper
public interface EchartsMapper {

    /**
     * 系统用户角色分布统计
     */
    List<EchartsDataVO> countUserByRoleType(@Param("roleType") Integer roleType);

    /**
     * 患者性别分布统计
     */
    List<EchartsDataVO> countPatientByGender(@Param("gender") Integer gender);

    /**
     * 就诊状态分布统计
     */
    List<EchartsDataVO> countMedicalRecordByStatus(@Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("status") Integer status);

    /**
     * 推送模版审核状态统计
     */
    List<EchartsDataVO> countPushTemplateByApproveStatus(@Param("approveStatus") Integer approveStatus);

    /**
     * 消息推送阅读状态统计
     */
    List<EchartsDataVO> countPushRecordByReadStatus(@Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("readStatus") Integer readStatus);

    /**
     * 咨询回复状态分布统计
     */
    List<EchartsDataVO> countConsultRecordByReplyStatus(@Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("replyStatus") Integer replyStatus);

}
