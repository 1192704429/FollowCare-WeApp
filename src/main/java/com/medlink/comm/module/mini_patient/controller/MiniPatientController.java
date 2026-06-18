package com.medlink.comm.module.mini_patient.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.medlink.comm.common.Result;
import com.medlink.comm.module.mini_patient.entity.MiniPatient;
import com.medlink.comm.module.mini_patient.service.MiniPatientService;
import com.medlink.comm.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author wuming
 * @description: 患者管理Controller
 */
@RestController
@RequestMapping("/mini_patient")
public class MiniPatientController {

    // Token缓存
    static final Map<String, Long> TOKEN_CACHE_MAP = new HashMap<>();
    
    // Token有效时间（7天）
    private static final long TOKEN_EXPIRATION_TIME = 7 * 24 * 60 * 60 * 1000;

    @Value("${mini-patient.default-verify-code:123456}")
    private String defaultVerifyCode;

    @Autowired
    private MiniPatientService miniPatientService;

    @Autowired
    private JwtUtil<LoginUser> jwtUtil;

    /**
     * 分页查询患者管理列表
     */
    @PostMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer current,
                       @RequestParam(defaultValue = "10") Integer size,
                       @RequestBody(required = false) MiniPatient entity) {
        if (entity == null) {
            entity = new MiniPatient();
        }
        return Result.success(miniPatientService.pageQuery(current, size, entity));
    }

    /**
     * 查询所有患者管理列表
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) MiniPatient entity) {
        if (entity == null) {
            entity = new MiniPatient();
        }
        List<MiniPatient> list = miniPatientService.listQuery(entity);
        return Result.success(list);
    }

    /**
     * 根据ID查询患者管理
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        MiniPatient miniPatient = miniPatientService.getById(id);
        if (miniPatient == null) {
            return Result.error("患者管理不存在");
        }
        return Result.success(miniPatient);
    }

    /**
     * 新增患者管理
     */
    @PostMapping
    public Result save(@RequestBody MiniPatient miniPatient) {
        miniPatient.setCreateTime(LocalDateTime.now());
        boolean success = miniPatientService.save(miniPatient);
        if (success) {
            return Result.success("新增成功", miniPatient);
        }
        return Result.error("新增失败");
    }

    /**
     * 更新患者管理
     */
    @PutMapping
    public Result update(@RequestBody MiniPatient miniPatient) {
        boolean success = miniPatientService.updateById(miniPatient);
        if (success) {
            return Result.success("更新成功", miniPatient);
        }
        return Result.error("更新失败");
    }

    /**
     * 根据ID删除患者管理
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = miniPatientService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 批量删除患者管理
     */
    @DeleteMapping("/batch")
    public Result deleteBatch(@RequestBody List<Long> ids) {
        boolean success = miniPatientService.removeByIds(ids);
        if (success) {
            return Result.success("批量删除成功");
        }
        return Result.error("批量删除失败");
    }

    /**
     * 患者登录
     * @param loginDTO 登录信息 {username, password}
     */
    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO) {
        if (StrUtil.isEmpty(loginDTO.getUsername())) {
            return Result.error("用户名不能为空");
        }
        if (StrUtil.isEmpty(loginDTO.getPassword())) {
            return Result.error("密码不能为空");
        }
        
        // 查询用户信息
        LambdaQueryWrapper<MiniPatient> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MiniPatient::getUsername, loginDTO.getUsername());
        MiniPatient patient = miniPatientService.getOne(queryWrapper);
        
        // 校验用户信息
        if (patient == null) {
            return Result.error("用户不存在");
        }
        
        // 校验账号状态
        if (patient.getStatus() != null && patient.getStatus() != 1) {
            return Result.error("账号已被禁用");
        }
        
        // 校验密码：直接比较原始密码
        if (!loginDTO.getPassword().equals(patient.getPassword())) {
            return Result.error("密码错误");
        }
        
        // 组装登录用户信息
        LoginUser loginUser = new LoginUser();
        loginUser.setId(patient.getId());
        loginUser.setName(patient.getRealName());
        loginUser.setAvatar(StrUtil.isNotEmpty(patient.getAvatar()) ? patient.getAvatar() : "");
        loginUser.setPhone(patient.getPhone());
        
        // 生成token
        String token = jwtUtil.createToken(loginUser);
        // 设置token到缓存中
        TOKEN_CACHE_MAP.put(token, System.currentTimeMillis());
        
        // 返回token和用户信息
        Map<String, Object> loginResult = new HashMap<>();
        loginResult.put("token", token);
        // 返回用户信息（不包含密码）
        patient.setPassword(null);
        loginResult.put("userInfo", patient);
        
        return Result.success(loginResult);
    }

    /**
     * 患者注册
     * @param registerDTO 注册信息 {username, password, phone, realName, ...}
     */
    @PostMapping("/register")
    public Result register(@RequestBody RegisterDTO registerDTO) {
        if (StrUtil.isEmpty(registerDTO.getUsername())) {
            return Result.error("用户名不能为空");
        }
        if (StrUtil.isEmpty(registerDTO.getPassword())) {
            return Result.error("密码不能为空");
        }
        if (StrUtil.isEmpty(registerDTO.getPhone())) {
            return Result.error("手机号不能为空");
        }
        
        // 检查用户名是否已存在
        LambdaQueryWrapper<MiniPatient> usernameWrapper = new LambdaQueryWrapper<>();
        usernameWrapper.eq(MiniPatient::getUsername, registerDTO.getUsername());
        if (miniPatientService.count(usernameWrapper) > 0) {
            return Result.error("用户名已存在");
        }
        
        // 检查手机号是否已存在
        LambdaQueryWrapper<MiniPatient> phoneWrapper = new LambdaQueryWrapper<>();
        phoneWrapper.eq(MiniPatient::getPhone, registerDTO.getPhone());
        if (miniPatientService.count(phoneWrapper) > 0) {
            return Result.error("手机号已被注册");
        }
        
        // 创建新患者
        MiniPatient patient = new MiniPatient();
        patient.setUsername(registerDTO.getUsername());
        // 直接保存原始密码
        patient.setPassword(registerDTO.getPassword());
        patient.setPhone(registerDTO.getPhone());
        patient.setRealName(registerDTO.getRealName());
        patient.setGender(registerDTO.getGender());
        patient.setAge(registerDTO.getAge());
        patient.setIdCard(registerDTO.getIdCard());
        patient.setMedicalHistory(registerDTO.getMedicalHistory());
        patient.setStatus(1); // 默认启用
        patient.setCreateTime(LocalDateTime.now());
        
        boolean success = miniPatientService.save(patient);
        if (success) {
            return Result.success("注册成功");
        }
        return Result.error("注册失败");
    }

    /**
     * 获取手机验证码
     * @param requestDTO {phone: 手机号}
     */
    @PostMapping("/getVerifyCode")
    public Result getVerifyCode(@RequestBody Map<String, String> requestDTO) {
        String phone = requestDTO.get("phone");
        if (StrUtil.isEmpty(phone)) {
            return Result.error("手机号不能为空");
        }
        
        // 验证手机号格式（简单验证）
        if (!phone.matches("^1[3-9]\\d{9}$")) {
            return Result.error("手机号格式不正确");
        }
        
        // 检查手机号是否已注册
        LambdaQueryWrapper<MiniPatient> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MiniPatient::getPhone, phone);
        MiniPatient patient = miniPatientService.getOne(queryWrapper);
        if (patient == null) {
            return Result.error("该手机号未注册");
        }
        
        // 使用配置文件中的默认验证码
        // 打印到控制台（开发测试用）
        System.out.println("手机号: " + phone + ", 验证码: " + defaultVerifyCode);
        
        return Result.success("验证码已发送");
    }

    /**
     * 重置密码（忘记密码）
     * @param resetPasswordDTO {phone, verifyCode, newPassword}
     */
    @PostMapping("/resetPassword")
    public Result resetPassword(@RequestBody ResetPasswordDTO resetPasswordDTO) {
        if (StrUtil.isEmpty(resetPasswordDTO.getPhone())) {
            return Result.error("手机号不能为空");
        }
        if (StrUtil.isEmpty(resetPasswordDTO.getVerifyCode())) {
            return Result.error("验证码不能为空");
        }
        if (StrUtil.isEmpty(resetPasswordDTO.getNewPassword())) {
            return Result.error("新密码不能为空");
        }
        
        // 验证验证码：直接比对默认验证码
        if (!resetPasswordDTO.getVerifyCode().equals(defaultVerifyCode)) {
            return Result.error("验证码错误");
        }
        
        // 查询用户
        LambdaQueryWrapper<MiniPatient> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MiniPatient::getPhone, resetPasswordDTO.getPhone());
        MiniPatient patient = miniPatientService.getOne(queryWrapper);
        if (patient == null) {
            return Result.error("用户不存在");
        }
        
        // 更新密码：直接保存原始密码
        patient.setPassword(resetPasswordDTO.getNewPassword());
        boolean success = miniPatientService.updateById(patient);
        if (success) {
            return Result.success("密码重置成功");
        }
        return Result.error("密码重置失败");
    }

    /**
     * 获取当前登录患者信息
     */
    @GetMapping("/current")
    public Result getCurrentPatient(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");
        if (StrUtil.isEmpty(authorization)) {
            return Result.error(401, "尚未登录");
        }
        // 处理 Bearer 前缀
        if (authorization.startsWith("Bearer ")) {
            authorization = authorization.substring(7);
        }
        
        // 验证token
        Long startTime = TOKEN_CACHE_MAP.get(authorization);
        if (startTime == null) {
            return Result.error(401, "登录状态已过期");
        }
        
        // 校验token是否过期
        if (System.currentTimeMillis() - startTime > TOKEN_EXPIRATION_TIME) {
            TOKEN_CACHE_MAP.remove(authorization);
            return Result.error(401, "登录状态已过期");
        }
        
        // 验证token签名
        boolean verifiedToken = jwtUtil.verifyToken(authorization);
        if (!verifiedToken) {
            return Result.error(401, "登录状态已过期");
        }
        
        // 解析token获取用户信息
        LoginUser loginUser = jwtUtil.parseToken(authorization, LoginUser.class);
        MiniPatient patient = miniPatientService.getById(loginUser.getId());
        if (patient == null) {
            return Result.error("用户不存在");
        }
        
        // 返回用户信息（不包含密码）
        patient.setPassword(null);
        return Result.success(patient);
    }

    /**
     * 修改密码
     * @param changePasswordDTO {oldPassword, newPassword}
     */
    @PostMapping("/changePassword")
    public Result changePassword(@RequestBody ChangePasswordDTO changePasswordDTO, HttpServletRequest request) {
        if (StrUtil.isEmpty(changePasswordDTO.getOldPassword())) {
            return Result.error("旧密码不能为空");
        }
        if (StrUtil.isEmpty(changePasswordDTO.getNewPassword())) {
            return Result.error("新密码不能为空");
        }
        
        // 获取当前登录用户
        String authorization = request.getHeader("Authorization");
        if (StrUtil.isEmpty(authorization)) {
            return Result.error(401, "尚未登录");
        }
        // 处理 Bearer 前缀
        if (authorization.startsWith("Bearer ")) {
            authorization = authorization.substring(7);
        }
        
        // 验证token
        Long startTime = TOKEN_CACHE_MAP.get(authorization);
        if (startTime == null) {
            return Result.error(401, "登录状态已过期");
        }
        
        boolean verifiedToken = jwtUtil.verifyToken(authorization);
        if (!verifiedToken) {
            return Result.error(401, "登录状态已过期");
        }
        
        // 解析token获取用户ID
        LoginUser loginUser = jwtUtil.parseToken(authorization, LoginUser.class);
        MiniPatient patient = miniPatientService.getById(loginUser.getId());
        if (patient == null) {
            return Result.error("用户不存在");
        }
        
        // 校验旧密码：直接比较原始密码
        if (!changePasswordDTO.getOldPassword().equals(patient.getPassword())) {
            return Result.error("旧密码错误");
        }
        
        // 检查新密码是否与旧密码相同
        if (changePasswordDTO.getNewPassword().equals(patient.getPassword())) {
            return Result.error("新密码不能与旧密码相同");
        }
        
        // 更新密码：直接保存原始密码
        patient.setPassword(changePasswordDTO.getNewPassword());
        boolean success = miniPatientService.updateById(patient);
        if (success) {
            return Result.success("密码修改成功");
        }
        return Result.error("密码修改失败");
    }

    /**
     * 登录请求DTO
     */
    @Data
    static class LoginDTO {
        private String username;
        private String password;
    }

    /**
     * 注册请求DTO
     */
    @Data
    static class RegisterDTO {
        private String username;
        private String password;
        private String phone;
        private String realName;
        private Integer gender;
        private Integer age;
        private String idCard;
        private String medicalHistory;
    }

    /**
     * 重置密码请求DTO
     */
    @Data
    static class ResetPasswordDTO {
        private String phone;
        private String verifyCode;
        private String newPassword;
    }

    /**
     * 修改密码请求DTO
     */
    @Data
    static class ChangePasswordDTO {
        private String oldPassword;
        private String newPassword;
    }

    /**
     * 登录用户信息（用于JWT token）
     */
    @Data
    static class LoginUser {
        private Long id;
        private String name;
        private String avatar;
        private String phone;
    }

}
