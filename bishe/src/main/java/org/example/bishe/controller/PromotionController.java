package org.example.bishe.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.example.bishe.entity.Admin;
import org.example.bishe.entity.Promotion;
import org.example.bishe.response.R;
import org.example.bishe.service.AdminService;
import org.example.bishe.service.PromotionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "优惠活动管理")
@RestController
@CrossOrigin
public class PromotionController {
    @Resource
    private PromotionService promotionService;
    @Resource
    private AdminService adminService;

    @Operation(summary = "添加优惠活动")
    @PostMapping("/promotion/add")
    public R add(@RequestBody Promotion promotion) {
        promotionService.save(promotion);
        return R.success("优惠活动添加成功");
    }

    @Operation(summary = "查询优惠活动列表")
    @PostMapping("/promotion/list")
    public R<PageInfo<Promotion>> list(@RequestBody Promotion promotion,
                                       @RequestParam Integer pageNum,
                                       @RequestParam Integer pageSize) {
        LambdaQueryWrapper<Promotion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(promotion.getUserName() != null, Promotion::getUserName, promotion.getUserName());
        queryWrapper.like(promotion.getPhone() != null, Promotion::getPhone, promotion.getPhone());
        queryWrapper.like(promotion.getGender() != null, Promotion::getGender, promotion.getGender());
        queryWrapper.like(promotion.getServicePackageName() != null, Promotion::getServicePackageName, promotion.getServicePackageName());
        queryWrapper.orderByDesc(Promotion::getId);
        PageHelper.startPage(pageNum, pageSize);
        List<Promotion> list = promotionService.list(queryWrapper);
        PageInfo<Promotion> pageInfo = new PageInfo(list);
        return R.data(pageInfo);
    }

    @Operation(summary = "修改优惠活动")
    @PostMapping("/promotion/update")
    public R update(@RequestBody Promotion promotion) {
        promotionService.updateById(promotion);
        return R.success("优惠活动修改成功");
    }

    @Operation(summary = "删除优惠预约用户")
    @PostMapping("/promotion/delete")
    public R delete(@RequestParam List<Long> ids) {
        promotionService.removeByIds(ids);
        return R.success("优惠预约用户删除成功");
    }

    @Operation(summary = "获取当前登录用户信息")
    @GetMapping("/promotion/current-user")
    public R<Admin> getCurrentUser() {
        Long userId = StpUtil.getLoginIdAsLong();
        Admin admin = adminService.getById(userId);
        // 只返回必要信息
        Admin userInfo = new Admin();
        userInfo.setName(admin.getName());
        userInfo.setSex(admin.getSex());
        userInfo.setTel(admin.getTel());
        return R.data(userInfo);
    }
}