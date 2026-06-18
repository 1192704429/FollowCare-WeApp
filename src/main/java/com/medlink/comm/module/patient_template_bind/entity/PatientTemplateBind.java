package com.medlink.comm.module.patient_template_bind.entity;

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
 * @description: 患者模版绑定实体类
 */
@Data
@TableName("patient_template_bind")
public class PatientTemplateBind implements Serializable {

    private static final long serialVersionUID=1L;

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 绑定编号(gen:PTB) */
    private String bindNo;
    /** 关联就诊 */
    private Long recordId;
    /** 关联模版 */
    private Long templateId;
    /** 起始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startDate;
    /** 绑定状态 */
    private Integer status;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /** 就诊编号(gen:MR) */
    @TableField(exist = false)
    private String recordNo;
    /** 模版名称 */
    @TableField(exist = false)
    private String templateName;
    /** 患者ID（用于查询条件，不映射到数据库表） */
    @TableField(exist = false)
    private Long patientId;


}
