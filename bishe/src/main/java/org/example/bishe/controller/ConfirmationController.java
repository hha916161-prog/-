package org.example.bishe.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.example.bishe.entity.ConfirmedPromotion;
import org.example.bishe.entity.ConfirmedReservation;
import org.example.bishe.entity.Promotion;
import org.example.bishe.entity.Reservation;
import org.example.bishe.response.R;
import org.example.bishe.service.ConfirmedPromotionService;
import org.example.bishe.service.ConfirmedReservationService;
import org.example.bishe.service.PromotionService;
import org.example.bishe.service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "确认管理")
@RestController
@CrossOrigin
public class ConfirmationController {
    @Resource
    private ReservationService reservationService;
    @Resource
    private PromotionService promotionService;
    @Resource
    private ConfirmedReservationService confirmedReservationService;
    @Resource
    private ConfirmedPromotionService confirmedPromotionService;

    @Operation(summary = "确认预约")
    @PostMapping("/confirmation/reservation/confirm")
    public R confirmReservation(@RequestParam Long id) {
        // 获取原始预约数据
        Reservation reservation = reservationService.getById(id);
        if (reservation == null) {
            return R.fail("预约不存在");
        }
        
        // 创建确认的预约数据
        ConfirmedReservation confirmedReservation = new ConfirmedReservation();
        confirmedReservation.setUserName(reservation.getUserName());
        confirmedReservation.setGender(reservation.getGender());
        confirmedReservation.setPhone(reservation.getPhone());
        confirmedReservation.setReservationDate(reservation.getReservationDate());
        confirmedReservation.setReservationTime(reservation.getReservationTime());
        confirmedReservation.setLicensePlate(reservation.getLicensePlate());
        confirmedReservation.setServiceItem(reservation.getServiceItem());
        confirmedReservation.setServicePackageId(reservation.getServicePackageId());
        confirmedReservation.setServicePackageName(reservation.getServicePackageName());
        confirmedReservation.setServicePackagePrice(reservation.getServicePackagePrice());
        confirmedReservation.setRemark(reservation.getRemark());
        confirmedReservation.setStatus(1); // 设置为已确认状态
        
        // 保存确认的预约数据
        confirmedReservationService.save(confirmedReservation);
        
        // 删除原始预约数据
        reservationService.removeById(id);
        
        return R.success("预约确认成功");
    }

    @Operation(summary = "确认优惠")
    @PostMapping("/confirmation/promotion/confirm")
    public R confirmPromotion(@RequestParam Long id) {
        // 获取原始优惠数据
        Promotion promotion = promotionService.getById(id);
        if (promotion == null) {
            return R.fail("优惠不存在");
        }
        
        // 创建确认的优惠数据
        ConfirmedPromotion confirmedPromotion = new ConfirmedPromotion();
        confirmedPromotion.setUserName(promotion.getUserName());
        confirmedPromotion.setPhone(promotion.getPhone());
        confirmedPromotion.setGender(promotion.getGender());
        confirmedPromotion.setServicePackageName(promotion.getServicePackageName());
        
        // 保存确认的优惠数据
        confirmedPromotionService.save(confirmedPromotion);
        
        // 删除原始优惠数据
        promotionService.removeById(id);
        
        return R.success("优惠确认成功");
    }

    @Operation(summary = "查询确认的预约列表")
    @PostMapping("/confirmation/reservation/list")
    public R<PageInfo<ConfirmedReservation>> listConfirmedReservations(@RequestBody ConfirmedReservation confirmedReservation,
                                                                     @RequestParam Integer pageNum,
                                                                     @RequestParam Integer pageSize) {
        LambdaQueryWrapper<ConfirmedReservation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(confirmedReservation.getUserName() != null, ConfirmedReservation::getUserName, confirmedReservation.getUserName());
        queryWrapper.like(confirmedReservation.getPhone() != null, ConfirmedReservation::getPhone, confirmedReservation.getPhone());
        queryWrapper.like(confirmedReservation.getServiceItem() != null, ConfirmedReservation::getServiceItem, confirmedReservation.getServiceItem());
        queryWrapper.orderByDesc(ConfirmedReservation::getId);
        PageHelper.startPage(pageNum, pageSize);
        List<ConfirmedReservation> list = confirmedReservationService.list(queryWrapper);
        PageInfo<ConfirmedReservation> pageInfo = new PageInfo(list);
        return R.data(pageInfo);
    }

    @Operation(summary = "查询确认的优惠列表")
    @PostMapping("/confirmation/promotion/list")
    public R<PageInfo<ConfirmedPromotion>> listConfirmedPromotions(@RequestBody ConfirmedPromotion confirmedPromotion,
                                                                 @RequestParam Integer pageNum,
                                                                 @RequestParam Integer pageSize) {
        LambdaQueryWrapper<ConfirmedPromotion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(confirmedPromotion.getUserName() != null, ConfirmedPromotion::getUserName, confirmedPromotion.getUserName());
        queryWrapper.like(confirmedPromotion.getPhone() != null, ConfirmedPromotion::getPhone, confirmedPromotion.getPhone());
        queryWrapper.like(confirmedPromotion.getServicePackageName() != null, ConfirmedPromotion::getServicePackageName, confirmedPromotion.getServicePackageName());
        queryWrapper.orderByDesc(ConfirmedPromotion::getId);
        PageHelper.startPage(pageNum, pageSize);
        List<ConfirmedPromotion> list = confirmedPromotionService.list(queryWrapper);
        PageInfo<ConfirmedPromotion> pageInfo = new PageInfo(list);
        return R.data(pageInfo);
    }
}