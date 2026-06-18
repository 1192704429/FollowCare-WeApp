package com.medlink.comm.basic.controller;

import com.medlink.comm.basic.service.EchartsService;
import com.medlink.comm.vo.EchartsDataVO;
import com.medlink.comm.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Date;
import com.alibaba.fastjson2.util.DateUtils;

/**
 * 图表可视化接口
 */
@RestController
@RequestMapping("/echarts")
public class EchartsController {

    @Autowired
    private EchartsService echartsService;

    /**
     * 系统用户角色分布统计
     */
    @PostMapping("/countUserByRoleType")
    public Result countUserByRoleType(@RequestBody Map<String, Object> params) {
        // 从 RequestBody 中提取参数
        Integer roleType = Optional.ofNullable(params.get("roleType"))
                .map(Object::toString)
                .filter(s -> !s.isBlank())
                .map(Integer::valueOf)
                .orElse(null);
        List<EchartsDataVO> data = echartsService.countUserByRoleType(roleType);
        return Result.success(data);
    }

    /**
     * 患者性别分布统计
     */
    @PostMapping("/countPatientByGender")
    public Result countPatientByGender(@RequestBody Map<String, Object> params) {
        // 从 RequestBody 中提取参数
        Integer gender = Optional.ofNullable(params.get("gender"))
                .map(Object::toString)
                .filter(s -> !s.isBlank())
                .map(Integer::valueOf)
                .orElse(null);
        List<EchartsDataVO> data = echartsService.countPatientByGender(gender);
        return Result.success(data);
    }

    /**
     * 就诊状态分布统计
     */
    @PostMapping("/countMedicalRecordByStatus")
    public Result countMedicalRecordByStatus(@RequestBody Map<String, Object> params) {
        // 从 RequestBody 中提取参数
        Date startTime = null;
        String startTimeStr = (String) params.get("startTime");
        if (startTimeStr != null && !startTimeStr.isBlank()) {
            startTime = DateUtils.parseDate(startTimeStr, "yyyy-MM-dd HH:mm:ss");
        }
        Date endTime = null;
        String endTimeStr = (String) params.get("endTime");
        if (endTimeStr != null && !endTimeStr.isBlank()) {
            endTime = DateUtils.parseDate(endTimeStr, "yyyy-MM-dd HH:mm:ss");
        }
        Integer status = Optional.ofNullable(params.get("status"))
                .map(Object::toString)
                .filter(s -> !s.isBlank())
                .map(Integer::valueOf)
                .orElse(null);
        List<EchartsDataVO> data = echartsService.countMedicalRecordByStatus(startTime, endTime, status);
        return Result.success(data);
    }

    /**
     * 推送模版审核状态统计
     */
    @PostMapping("/countPushTemplateByApproveStatus")
    public Result countPushTemplateByApproveStatus(@RequestBody Map<String, Object> params) {
        // 从 RequestBody 中提取参数
        Integer approveStatus = Optional.ofNullable(params.get("approveStatus"))
                .map(Object::toString)
                .filter(s -> !s.isBlank())
                .map(Integer::valueOf)
                .orElse(null);
        List<EchartsDataVO> data = echartsService.countPushTemplateByApproveStatus(approveStatus);
        return Result.success(data);
    }

    /**
     * 消息推送阅读状态统计
     */
    @PostMapping("/countPushRecordByReadStatus")
    public Result countPushRecordByReadStatus(@RequestBody Map<String, Object> params) {
        // 从 RequestBody 中提取参数
        Date startTime = null;
        String startTimeStr = (String) params.get("startTime");
        if (startTimeStr != null && !startTimeStr.isBlank()) {
            startTime = DateUtils.parseDate(startTimeStr, "yyyy-MM-dd HH:mm:ss");
        }
        Date endTime = null;
        String endTimeStr = (String) params.get("endTime");
        if (endTimeStr != null && !endTimeStr.isBlank()) {
            endTime = DateUtils.parseDate(endTimeStr, "yyyy-MM-dd HH:mm:ss");
        }
        Integer readStatus = Optional.ofNullable(params.get("readStatus"))
                .map(Object::toString)
                .filter(s -> !s.isBlank())
                .map(Integer::valueOf)
                .orElse(null);
        List<EchartsDataVO> data = echartsService.countPushRecordByReadStatus(startTime, endTime, readStatus);
        return Result.success(data);
    }

    /**
     * 咨询回复状态分布统计
     */
    @PostMapping("/countConsultRecordByReplyStatus")
    public Result countConsultRecordByReplyStatus(@RequestBody Map<String, Object> params) {
        // 从 RequestBody 中提取参数
        Date startTime = null;
        String startTimeStr = (String) params.get("startTime");
        if (startTimeStr != null && !startTimeStr.isBlank()) {
            startTime = DateUtils.parseDate(startTimeStr, "yyyy-MM-dd HH:mm:ss");
        }
        Date endTime = null;
        String endTimeStr = (String) params.get("endTime");
        if (endTimeStr != null && !endTimeStr.isBlank()) {
            endTime = DateUtils.parseDate(endTimeStr, "yyyy-MM-dd HH:mm:ss");
        }
        Integer replyStatus = Optional.ofNullable(params.get("replyStatus"))
                .map(Object::toString)
                .filter(s -> !s.isBlank())
                .map(Integer::valueOf)
                .orElse(null);
        List<EchartsDataVO> data = echartsService.countConsultRecordByReplyStatus(startTime, endTime, replyStatus);
        return Result.success(data);
    }

}
