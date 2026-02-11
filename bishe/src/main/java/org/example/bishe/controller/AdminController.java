package org.example.bishe.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.example.bishe.entity.Admin;
import org.example.bishe.exception.BussinessException;
import org.example.bishe.response.R;
import org.example.bishe.response.ResponseCode;
import org.example.bishe.service.AdminService;
import org.example.bishe.util.CaptchCache;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(name = "管理员信息管理")
@RestController
public class AdminController {
    @Resource//管理员服务接入
    private AdminService adminService;
    @Resource//管理员服务接入
    private CaptchCache captchCache;
    @Operation(summary = "添加管理员信息")
    @PostMapping("/admin/add")
    @CrossOrigin
    public R add(@RequestBody Admin admin){
        LambdaQueryWrapper<Admin> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Admin::getUsername, admin.getUsername());
        Long count = adminService.count(queryWrapper);
        if (count > 0){
            throw new BussinessException(ResponseCode.USERNAME_EXIST);
        }
        adminService.save(admin);
        return R.success();
    }
    @Operation(summary = "查询管理员信息")
    @PostMapping  ("/admin/list")
    @CrossOrigin

    public R<PageInfo<Admin>> list(@RequestBody Admin admin,@RequestParam Integer pageNum, @RequestParam Integer pageSize){
        LambdaQueryWrapper<Admin> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(admin.getName() != null, Admin::getName, admin.getName());
        queryWrapper.like(admin.getTel() != null, Admin::getTel, admin.getTel());
        queryWrapper.orderByDesc(Admin::getId);//排序按照id降序排列
        PageHelper.startPage(pageNum, pageSize);
        List<Admin> list = adminService.list(queryWrapper);
        PageInfo<Admin> pageInfo = new PageInfo(list);
     return R.data(pageInfo);
    }
    @Operation(summary = "修改管理员信息")
    @PostMapping("/admin/update")
    @CrossOrigin
    public  R upadate(@RequestBody Admin admin){
        adminService.updateById(admin);
        return R.success();
    }
    @Operation(summary = "删除管理员信息")

    @PostMapping("/admin/delete")
    @CrossOrigin
    public  R delete(@RequestParam List<Long>ids){
        adminService.removeByIds(ids);
        return R.success();
    }
    @Operation(summary = "管理员登陆")
    @PostMapping("/admin/login")
    @CrossOrigin
    public R<Admin> login(@RequestBody Admin admin){
        //验证验证码
        if(StringUtils.isBlank(admin.getCaptchaId()) || StringUtils.isBlank(admin.getCaptchaCode())){
            throw new BussinessException(ResponseCode.CAPTCHA_ERROR);
        }
        boolean flag = captchCache.validateCaptcha(admin.getCaptchaId(), admin.getCaptchaCode());
        if (!flag){
            throw new BussinessException(ResponseCode.CAPTCHA_ERROR);
        }
        LambdaQueryWrapper<Admin> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Admin::getUsername, admin.getUsername());
        queryWrapper.eq(Admin::getUserpwd, admin.getUserpwd());
        Admin admin1 = adminService.getOne(queryWrapper);//获取用户信息
        if (admin1 == null){
            throw new BussinessException(ResponseCode.USERNAME_USERPWD_ERROR);
        }
        StpUtil.login(admin1.getId());//登陆
        admin1.setToken(StpUtil.getTokenValue());


        return R.data(admin1);
    }
    @PostMapping("/admin/loginout")
    @CrossOrigin
    public R logout(){
        StpUtil.logout();
        return R.success();
    }
}
