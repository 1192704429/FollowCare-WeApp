package com.medlink.comm.module.mini_patient.entity;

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
 * @description: 患者管理实体类
 */
@Data
@TableName("mini_patient")
public class MiniPatient implements Serializable {

    private static final long serialVersionUID=1L;

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 登录账号 */
    private String username;
    /** 登录密码 */
    private String password;
    /** 患者姓名 */
    private String realName;
    /** 手机号 */
    private String phone;
    /** 头像 */
    private String avatar;
    /** 性别 */
    private Integer gender;
    /** 年龄 */
    private Integer age;
    /** 身份证号 */
    private String idCard;
    /** 既往病史 */
    private String medicalHistory;
    /** 账号状态 */
    private Integer status;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;


}
