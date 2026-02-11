package org.example.bishe.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@TableName("admin")
@Schema(description = "管理员")
public class Admin {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Schema(description = "用户名")
    private String username;
    @Schema(description = "密码")
    private String userpwd;
    @Schema(description = "姓名")
    private String name;
    @Schema(description = "性别")
    private String sex;
    @Schema(description = "手机号")
    private String tel;
    @Schema(description = "头像")
    private String headurl;
    @TableField(exist = false)//不映射数据库字段不存在数据库中
    private String captchaId;
    @TableField(exist = false)
    private String captchaCode;
    @TableField(exist = false)
    private String token;
}
