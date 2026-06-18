package com.medlink.comm.module.medical_knowledge.controller;

import com.medlink.comm.common.Result;
import com.medlink.comm.module.medical_knowledge.entity.MedicalKnowledge;
import com.medlink.comm.module.medical_knowledge.service.MedicalKnowledgeService;
import com.medlink.comm.util.JwtUtil;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import com.medlink.comm.vo.SelectVO;

/**
 * @author wuming
 * @description: 医疗知识管理Controller
 */
@RestController
@RequestMapping("/medical_knowledge")
public class MedicalKnowledgeController {

    @Autowired
    private MedicalKnowledgeService medicalKnowledgeService;

    @Autowired
    private JwtUtil<LoginUser> jwtUtil;

    /**
     * 分页查询医疗知识管理列表
     * 管理员可以看到全部数据，医生只能看到自己的数据
     */
    @PostMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer current,
                       @RequestParam(defaultValue = "10") Integer size,
                       @RequestBody(required = false) MedicalKnowledge entity,
                       @RequestHeader(value = "Authorization", required = false) String token) {
        if (entity == null) {
            entity = new MedicalKnowledge();
        }
        // 从token中获取当前登录用户信息
        try {
            if (token != null) {
                // 处理 Bearer 前缀
                String actualToken = token;
                if (token.startsWith("Bearer ")) {
                    actualToken = token.substring(7);
                }
                LoginUser loginUser = jwtUtil.parseToken(actualToken, LoginUser.class);
                if (loginUser != null && loginUser.getId() != null) {
                    // 只有非管理员（医生）才需要按doctorId过滤
                    // role为"admin"表示管理员，可以看到全部数据
                    if (loginUser.getRole() == null || !"admin".equals(loginUser.getRole())) {
                        entity.setDoctorId(loginUser.getId());
                    }
                }
            }
        } catch (Exception e) {
            // token解析失败，忽略
        }
        return Result.success(medicalKnowledgeService.pageQuery(current, size, entity));
    }

    /**
     * 查询所有医疗知识管理列表
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) MedicalKnowledge entity) {
        if (entity == null) {
            entity = new MedicalKnowledge();
        }
        List<MedicalKnowledge> list = medicalKnowledgeService.listQuery(entity);
        return Result.success(list);
    }

    /**
     * 根据ID查询医疗知识管理
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        MedicalKnowledge medicalKnowledge = medicalKnowledgeService.getById(id);
        if (medicalKnowledge == null) {
            return Result.error("医疗知识管理不存在");
        }
        return Result.success(medicalKnowledge);
    }

    /**
     * 新增医疗知识管理（自动填充当前登录医生，状态默认为启用）
     */
    @PostMapping
    public Result save(@RequestBody MedicalKnowledge medicalKnowledge,
                       @RequestHeader(value = "Authorization", required = false) String token) {
        medicalKnowledge.setCreateTime(LocalDateTime.now());
        
        // 从token中获取当前登录医生ID并自动填充
        try {
            if (token != null) {
                // 处理 Bearer 前缀
                String actualToken = token;
                if (token.startsWith("Bearer ")) {
                    actualToken = token.substring(7);
                }
                LoginUser loginUser = jwtUtil.parseToken(actualToken, LoginUser.class);
                if (loginUser != null && loginUser.getId() != null) {
                    medicalKnowledge.setDoctorId(loginUser.getId());
                }
            }
        } catch (Exception e) {
            // token解析失败，忽略
        }
        
        // 如果状态为空，默认设置为启用（1）
        if (medicalKnowledge.getStatus() == null) {
            medicalKnowledge.setStatus(1);
        }
        
        boolean success = medicalKnowledgeService.save(medicalKnowledge);
        if (success) {
            return Result.success("新增成功", medicalKnowledge);
        }
        return Result.error("新增失败");
    }

    /**
     * 更新医疗知识管理
     */
    @PutMapping
    public Result update(@RequestBody MedicalKnowledge medicalKnowledge) {
        boolean success = medicalKnowledgeService.updateById(medicalKnowledge);
        if (success) {
            return Result.success("更新成功", medicalKnowledge);
        }
        return Result.error("更新失败");
    }

    /**
     * 根据ID删除医疗知识管理
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = medicalKnowledgeService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 批量删除医疗知识管理
     */
    @DeleteMapping("/batch")
    public Result deleteBatch(@RequestBody List<Long> ids) {
        boolean success = medicalKnowledgeService.removeByIds(ids);
        if (success) {
            return Result.success("批量删除成功");
        }
        return Result.error("批量删除失败");
    }

    /**
     * 下拉数据接口：sys_user（医生）
     */
    @GetMapping("/select/listSysDoctor")
    public Result listSysDoctor() {
        List<SelectVO> list = medicalKnowledgeService.listSysDoctor();
        return Result.success(list);
    }

    /**
     * 登录用户信息（用于JWT token）
     */
    @Data
    static class LoginUser {
        private Long id;
        private String name;
        private String avatar;
        private String introduction;
        private String role;
    }

}
