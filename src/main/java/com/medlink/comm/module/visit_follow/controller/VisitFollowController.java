package com.medlink.comm.module.visit_follow.controller;

import com.medlink.comm.common.Result;
import com.medlink.comm.module.visit_follow.entity.VisitFollow;
import com.medlink.comm.module.visit_follow.service.VisitFollowService;
import com.medlink.comm.util.JwtUtil;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import com.medlink.comm.vo.SelectVO;

/**
 * @author wuming
 * @description: 患者回访管理Controller
 */
@RestController
@RequestMapping("/visit_follow")
public class VisitFollowController {

    @Autowired
    private VisitFollowService visitFollowService;

    @Autowired
    private JwtUtil<LoginUser> jwtUtil;

    /**
     * 分页查询患者回访管理列表
     * 管理员可以看到全部数据，医生只能看到自己的数据
     */
    @PostMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer current,
                       @RequestParam(defaultValue = "10") Integer size,
                       @RequestBody(required = false) VisitFollow entity,
                       @RequestHeader(value = "Authorization", required = false) String token) {
        if (entity == null) {
            entity = new VisitFollow();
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
        return Result.success(visitFollowService.pageQuery(current, size, entity));
    }

    /**
     * 查询所有患者回访管理列表
     * 小程序患者登录：仅返回当前患者本人的回访（以 token 为准，忽略请求体中的患者 ID）
     */
    @PostMapping("/list")
    public Result list(@RequestBody(required = false) VisitFollow entity,
                       @RequestHeader(value = "Authorization", required = false) String token) {
        if (entity == null) {
            entity = new VisitFollow();
        }
        LoginUser loginUser = parseLoginUser(token);
        if (isMiniPatientUser(loginUser)) {
            entity.setPatientId(loginUser.getId());
        }
        List<VisitFollow> list = visitFollowService.listQuery(entity);
        return Result.success(list);
    }

    /**
     * 根据ID查询患者回访管理
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id,
                          @RequestHeader(value = "Authorization", required = false) String token) {
        VisitFollow visitFollow = visitFollowService.getById(id);
        if (visitFollow == null) {
            return Result.error("患者回访管理不存在");
        }
        LoginUser loginUser = parseLoginUser(token);
        if (isMiniPatientUser(loginUser)
                && !Objects.equals(loginUser.getId(), visitFollow.getPatientId())) {
            return Result.error("无权查看此回访记录");
        }
        return Result.success(visitFollow);
    }

    /**
     * 新增患者回访管理
     */
    @PostMapping
    public Result save(@RequestBody VisitFollow visitFollow) {
        visitFollow.setCreateTime(LocalDateTime.now());
        // 如果回访编号为空，自动生成
        if (visitFollow.getFollowNo() == null || visitFollow.getFollowNo().trim().isEmpty()) {
            String followNo = generateFollowNo();
            visitFollow.setFollowNo(followNo);
        }
        boolean success = visitFollowService.save(visitFollow);
        if (success) {
            return Result.success("新增成功", visitFollow);
        }
        return Result.error("新增失败");
    }

    /**
     * 更新患者回访管理
     */
    @PutMapping
    public Result update(@RequestBody VisitFollow visitFollow,
                         @RequestHeader(value = "Authorization", required = false) String token) {
        if (visitFollow == null || visitFollow.getId() == null) {
            return Result.error("回访记录ID不能为空");
        }
        VisitFollow existing = visitFollowService.getById(visitFollow.getId());
        if (existing == null) {
            return Result.error("患者回访管理不存在");
        }
        LoginUser loginUser = parseLoginUser(token);
        if (isMiniPatientUser(loginUser)
                && !Objects.equals(loginUser.getId(), existing.getPatientId())) {
            return Result.error("无权修改此回访记录");
        }
        boolean success = visitFollowService.updateById(visitFollow);
        if (success) {
            return Result.success("更新成功", visitFollow);
        }
        return Result.error("更新失败");
    }

    /**
     * 医生回复接口
     */
    @PostMapping("/reply")
    public Result reply(@RequestBody DoctorReplyRequest request,
                        @RequestHeader(value = "Authorization", required = false) String token) {
        if (request == null || request.getId() == null) {
            return Result.error("回访记录ID不能为空");
        }
        if (request.getReplyContent() == null || request.getReplyContent().trim().isEmpty()) {
            return Result.error("回复内容不能为空");
        }
        
        // 从token中获取当前登录医生ID
        Long doctorId = null;
        try {
            if (token != null) {
                String actualToken = token;
                if (token.startsWith("Bearer ")) {
                    actualToken = token.substring(7);
                }
                LoginUser loginUser = jwtUtil.parseToken(actualToken, LoginUser.class);
                if (loginUser != null && loginUser.getId() != null) {
                    doctorId = loginUser.getId();
                }
            }
        } catch (Exception e) {
            return Result.error("获取登录信息失败");
        }
        
        if (doctorId == null) {
            return Result.error("请先登录");
        }
        
        // 查询回访记录
        VisitFollow visitFollow = visitFollowService.getById(request.getId());
        if (visitFollow == null) {
            return Result.error("回访记录不存在");
        }
        
        // 验证是否为当前医生的回访记录
        if (!doctorId.equals(visitFollow.getDoctorId())) {
            return Result.error("无权操作此回访记录");
        }
        
        // 更新回复内容
        visitFollow.setReplyContent(request.getReplyContent().trim());
        
        boolean success = visitFollowService.updateById(visitFollow);
        if (success) {
            return Result.success("回复成功", visitFollow);
        }
        return Result.error("回复失败");
    }

    /**
     * 根据ID删除患者回访管理
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = visitFollowService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 批量删除患者回访管理
     */
    @DeleteMapping("/batch")
    public Result deleteBatch(@RequestBody List<Long> ids) {
        boolean success = visitFollowService.removeByIds(ids);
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
        List<SelectVO> list = visitFollowService.listSysDoctor();
        return Result.success(list);
    }

    /**
     * 下拉数据接口：mini_patient
     */
    @GetMapping("/select/listMiniPatient")
    public Result listMiniPatient() {
        List<SelectVO> list = visitFollowService.listMiniPatient();
        return Result.success(list);
    }

    /**
     * 医生回复请求参数
     */
    @Data
    static class DoctorReplyRequest {
        /** 回访记录ID */
        private Long id;
        /** 医生回复内容 */
        private String replyContent;
    }

    /**
     * 生成回访编号：VF + yyyyMMdd + 4位序号
     */
    private static String stripBearer(String token) {
        if (token == null) {
            return null;
        }
        if (token.startsWith("Bearer ")) {
            return token.substring(7);
        }
        return token;
    }

    private LoginUser parseLoginUser(String token) {
        try {
            String actualToken = stripBearer(token);
            if (actualToken == null || actualToken.isEmpty()) {
                return null;
            }
            return jwtUtil.parseToken(actualToken, LoginUser.class);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 小程序患者 JWT 无 role、无 introduction；后台 sys_user 登录 JWT 含二者。
     */
    private static boolean isMiniPatientUser(LoginUser loginUser) {
        if (loginUser == null || loginUser.getId() == null) {
            return false;
        }
        boolean noRole = loginUser.getRole() == null || loginUser.getRole().isEmpty();
        boolean noIntro = loginUser.getIntroduction() == null || loginUser.getIntroduction().isEmpty();
        return noRole && noIntro;
    }

    private String generateFollowNo() {
        String dateStr = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 查询所有回访记录（传入空的查询条件）
        List<VisitFollow> allRecords = visitFollowService.listQuery(new VisitFollow());
        // 过滤出当天的记录（根据followNo前缀或createTime）
        long todayCount = allRecords.stream()
                .filter(r -> {
                    if (r.getFollowNo() != null && r.getFollowNo().startsWith("VF" + dateStr)) {
                        return true;
                    }
                    // 如果没有followNo，根据createTime判断
                    if (r.getCreateTime() != null) {
                        String createDateStr = r.getCreateTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
                        return createDateStr.equals(dateStr);
                    }
                    return false;
                })
                .count();
        // 生成序号（从1开始，4位数字，不足补0）
        String sequence = String.format("%04d", todayCount + 1);
        return "VF" + dateStr + sequence;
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
