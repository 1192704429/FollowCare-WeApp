package com.medlink.comm.module.consult_record.entity;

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
 * @description: 咨询问答管理实体类
 */
@Data
@TableName("consult_record")
public class ConsultRecord implements Serializable {

    private static final long serialVersionUID=1L;

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 咨询编号(gen:CR) */
    private String consultNo;
    /** 关联患者 */
    private Long patientId;
    /** 关联医生 */
    private Long doctorId;
    /** 咨询问题 */
    private String question;
    /** AI回复 */
    private String aiReply;
    /** 医生回复 */
    private String doctorReply;
    /** 回复状态 */
    private Integer replyStatus;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /** 患者姓名 */
    @TableField(exist = false)
    private String realName;


}
