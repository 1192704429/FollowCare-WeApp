package com.medlink.comm.module.push_template_item.entity;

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
 * @description: 推送模版阶段配置实体类
 */
@Data
@TableName("push_template_item")
public class PushTemplateItem implements Serializable {

    private static final long serialVersionUID=1L;

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 所属模版 */
    private Long templateId;
    /** 阶段名称 */
    private String stageName;
    /** 偏移天数 */
    private Integer offsetDays;
    /** 推送内容 */
    private String pushContent;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /** 模版名称 */
    @TableField(exist = false)
    private String templateName;


}
