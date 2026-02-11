package org.example.bishe.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@TableName("reservation")
@Schema(description = "预约信息")
public class Reservation {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Schema(description = "用户姓名")
    private String userName;
    @Schema(description = "性别")
    private String gender;
    @Schema(description = "联系电话")
    private String phone;
    @Schema(description = "预约日期")
    private String reservationDate;
    @Schema(description = "预约时间")
    private String reservationTime;
    @Schema(description = "车牌号")
    private String licensePlate;
    @Schema(description = "服务项目")
    private String serviceItem;
    @Schema(description = "服务套餐ID")
    private Integer servicePackageId;
    @Schema(description = "服务套餐名称")
    private String servicePackageName;
    @Schema(description = "服务套餐价格")
    private String servicePackagePrice;
    @Schema(description = "备注")
    private String remark;
    @Schema(description = "状态 0-待确认 1-已确认 2-已完成 3-已取消")
    private Integer status;
}
