package org.example.bishe.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@TableName("confirmpromotion")
@Schema(description = "确认的优惠信息")
public class ConfirmedPromotion {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Schema(description = "用户姓名")
    private String userName;
    @Schema(description = "联系电话")
    private String phone;
    @Schema(description = "性别")
    private String gender;
    @Schema(description = "服务套餐名称")
    private String servicePackageName;
}