package com.medlink.comm.module.medical_record.vo;

import lombok.Data;
import java.io.Serializable;

/**
 * @author wuming
 * @description: 患者分组视图对象（用于就诊管理按患者分组展示）
 */
@Data
public class PatientGroupVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 患者ID */
    private Long patientId;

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

    /** 就诊记录数量 */
    private Long recordCount;

    /** 最后就诊时间 */
    private String lastVisitDate;

}
