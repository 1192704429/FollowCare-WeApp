package com.medlink.comm.module.sys_user.controller;

import com.medlink.comm.common.Result;
import com.medlink.comm.vo.SelectVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.medlink.comm.module.sys_user.mapper.SysUserMapper;

import java.util.List;

/**
 * @author wuming
 * @description: 医生管理Controller（兼容旧接口）
 */
@RestController
@RequestMapping("/sys_doctor")
public class SysDoctorController {

    @Autowired
    private SysUserMapper sysUserMapper;

    /**
     * 查询医生列表（下拉选项）
     * 兼容旧接口：/sys_doctor/list
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) Object params) {
        // 查询 sys_user 表中 role_type = '1' 且 status = 1 的医生
        List<SelectVO> list = sysUserMapper.listSysDoctor();
        return Result.success(list);
    }

}
