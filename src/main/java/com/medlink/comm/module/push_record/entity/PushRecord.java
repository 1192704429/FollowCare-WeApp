package com.medlink.comm.module.push_record.entity;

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
 * @description: 消息推送记录实体类
 */
@Data
@TableName("push_record")
public class PushRecord implements Serializable {

    private static final long serialVersionUID=1L;

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 推送编号(gen:PR) */
    private String pushNo;
    /** 关联绑定 */
    private Long bindId;
    /** 关联患者 */
    private Long patientId;
    /** 推送内容 */
    private String pushContent;
    /** 推送时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime pushTime;
    /** 阅读状态 */
    private Integer readStatus;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /** 绑定编号(gen:PTB) */
    @TableField(exist = false)
    private String bindNo;
    /** 患者姓名 */
    @TableField(exist = false)
    private String realName;

    /**
     * 就诊ID（用于查询，非表字段）
     */
    @TableField(exist = false)
    private Long recordId;

    /**
     * 模板名称（用于显示，非表字段）
     */
    @TableField(exist = false)
    private String templateName;

    /**
     * 阶段名称（用于显示，非表字段）
     */
    @TableField(exist = false)
    private String stageName;


}
