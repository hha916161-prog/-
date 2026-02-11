package org.example.bishe.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.example.bishe.entity.Message;
import org.example.bishe.response.R;
import org.example.bishe.service.MessageService;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Tag(name = "留言管理")
@RestController
@CrossOrigin
public class MessageController {
    @Resource
    private MessageService messageService;

    @Operation(summary = "添加留言")
    @PostMapping("/message/add")
    public R add(@RequestBody Message message) {
        messageService.save(message);
        return R.success("留言添加成功");
    }

    @Operation(summary = "查询留言列表")
    @PostMapping("/message/list")
    public R<PageInfo<Message>> list(@RequestBody Message message, @RequestParam Integer pageNum, @RequestParam Integer pageSize) {
        LambdaQueryWrapper<Message> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(message.getUserName() != null, Message::getUserName, message.getUserName());
        queryWrapper.like(message.getPhone() != null, Message::getPhone, message.getPhone());
        queryWrapper.orderByDesc(Message::getId);
        PageHelper.startPage(pageNum, pageSize);
        List<Message> list = messageService.list(queryWrapper);
        PageInfo<Message> pageInfo = new PageInfo(list);
        return R.data(pageInfo);
    }

    @Operation(summary = "删除留言")
    @PostMapping("/message/delete")
    public R delete(@RequestParam List<Long> ids) {
        messageService.removeByIds(ids);
        return R.success("留言删除成功");
    }
}