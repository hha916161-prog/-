package org.example.bishe.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.example.bishe.entity.Promotion;
import org.example.bishe.entity.Reservation;
import org.example.bishe.response.R;
import org.example.bishe.service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "预约管理")
@RestController
@CrossOrigin
public class ReservationController {
    @Resource
    private ReservationService reservationService;

//    @Operation(summary = "添加预约")
//    @PostMapping("/reservation/add")
//    public R add(@RequestBody Reservation reservation) {
//        reservation.setStatus(0);
//        reservationService.save(reservation);
//        return R.success("预约添加成功");
//    }


    @Operation(summary = "添加洗车预约")
    @PostMapping("/reservation/car-wash/add")
    public R addCarWashAppointment(@RequestBody Reservation reservation) {
        reservation.setStatus(0);
        reservation.setServiceItem("洗车服务");
        reservationService.save(reservation);
        return R.success("洗车预约成功");
    }

    @Operation(summary = "查询预约列表")
    @PostMapping("/reservation/list")
    public R<PageInfo<Reservation>> list(@RequestBody Reservation reservation,@RequestParam Integer pageNum, @RequestParam Integer pageSize) {
        LambdaQueryWrapper<Reservation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(reservation.getUserName() != null, Reservation::getUserName, reservation.getUserName());
        queryWrapper.like(reservation.getPhone() != null, Reservation::getPhone, reservation.getPhone());
        queryWrapper.eq(reservation.getStatus() != null, Reservation::getStatus, reservation.getStatus());
        queryWrapper.orderByDesc(Reservation::getId);
        PageHelper.startPage(pageNum, pageSize);
        List<Reservation> list = reservationService.list(queryWrapper);
        PageInfo<Reservation> pageInfo = new PageInfo(list);
        return R.data(pageInfo);
    }

    @Operation(summary = "修改预约")
    @PostMapping("/reservation/update")
    public R update(@RequestBody Reservation reservation) {
        reservationService.updateById(reservation);
        return R.success("预约修改成功");
    }

    @Operation(summary = "删除预约")
    @PostMapping("/reservation/delete")
    public R delete(@RequestParam List<Long> ids) {
        reservationService.removeByIds(ids);
        return R.success("预约删除成功");
    }

}
