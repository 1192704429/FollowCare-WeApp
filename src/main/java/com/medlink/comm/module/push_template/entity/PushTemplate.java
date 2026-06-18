package com.medlink.comm.module.push_template.entity;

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
 * @description: 推送模版管理实体类
 */
@Data
@TableName("push_template")
public class PushTemplate implements Serializable {

    private static final long serialVersionUID=1L;

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 模版名称 */
    private String templateName;
    /** 模版标题 */
    private String title;
    /** 提交医生 */
    private Long doctorId;
    /** 审核状态 */
    private Integer approveStatus;
    /** 审核备注 */
    private String remark;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 提交医生姓名（关联 sys_user.real_name，非表字段）
     */
    @TableField(exist = false)
    private String doctorName;

    /**
     * 排除的审核状态（用于查询时排除特定状态，非表字段）
     */
    @TableField(exist = false)
    private Integer excludeApproveStatus;


}
