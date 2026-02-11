package org.example.bishe.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@TableName("message")
@Schema(description = "留言信息")
public class Message {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Schema(description = "用户姓名")
    private String userName;
    @Schema(description = "联系电话")
    private String phone;
    @Schema(description = "留言内容")
    private String content;
}