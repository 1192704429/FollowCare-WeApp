package com.medlink.comm.module.visit_follow.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author wuming
 * @description: 患者回访管理实体类
 */
@Data
@TableName("visit_follow")
public class VisitFollow implements Serializable {

    private static final long serialVersionUID=1L;

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 回访编号(gen:VF) */
    private String followNo;
    /** 关联医生 */
    private Long doctorId;
    /** 关联患者 */
    private Long patientId;
    /** 回访图片 */
    private String followImg;
    /** 回访内容 */
    private String followContent;
    /** 医生回复 */
    private String replyContent;
    /** 回访时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime followTime;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /** 患者姓名 */
    @TableField(exist = false)
    private String realName;

    /** 医生姓名（关联 sys_user.real_name，非表字段） */
    @TableField(exist = false)
    private String doctorName;

    /** 医生头像（关联 sys_user.avatar，非表字段） */
    @TableField(exist = false)
    private String doctorAvatar;


}
