package com.medlink.comm.module.medical_record.entity;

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
 * @description: 就诊管理实体类
 */
@Data
@TableName("medical_record")
public class MedicalRecord implements Serializable {

    private static final long serialVersionUID=1L;

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 就诊编号(gen:MR) */
    private String recordNo;
    /** 关联医生 */
    private Long doctorId;
    /** 关联患者 */
    private Long patientId;
    /** 诊断结果 */
    private String diagnosis;
    /** 医嘱内容 */
    private String advice;
    /** 就诊日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime visitDate;
    /** 就诊状态 */
    private Integer status;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /** 患者姓名 */
    @TableField(exist = false)
    private String realName;

    /**
     * 管理医生姓名（关联 sys_user.real_name，非表字段）
     */
    @TableField(exist = false)
    private String doctorName;

    /**
     * 医生头像（关联 sys_user.avatar，非表字段）
     */
    @TableField(exist = false)
    private String doctorAvatar;

    /**
     * 医生职称（关联 sys_user.title，非表字段）
     */
    @TableField(exist = false)
    private String doctorTitle;

    /**
     * 医生科室（关联 sys_user.department，非表字段）
     */
    @TableField(exist = false)
    private String doctorDepartment;

    /**
     * 医生擅长领域（关联 sys_user.specialty，非表字段）
     */
    @TableField(exist = false)
    private String doctorSpecialty;

    /**
     * 医生个人简介（关联 sys_user.introduction，非表字段）
     */
    @TableField(exist = false)
    private String doctorIntroduction;


}
