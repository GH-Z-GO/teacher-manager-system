package com.grade.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.entity.Message;
import com.grade.mapper.MessageMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/message")
public class MessageController {
    
    @Autowired
    private MessageMapper messageMapper;
    
    @GetMapping("/page")
    public R<Page<Message>> getPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) Long receiverId,
            @RequestParam(required = false) Integer isRead) {
        Page<Message> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Message> wrapper = new LambdaQueryWrapper<>();
        if (receiverId != null) {
            wrapper.eq(Message::getReceiverId, receiverId);
        }
        if (isRead != null) {
            wrapper.eq(Message::getIsRead, isRead);
        }
        wrapper.orderByDesc(Message::getCreateTime);
        return R.success(messageMapper.selectPage(page, wrapper));
    }
    
    @GetMapping("/{id}")
    public R<Message> getById(@PathVariable Long id) {
        return R.success(messageMapper.selectById(id));
    }
    
    @PostMapping
    public R<String> add(@RequestBody Message message) {
        messageMapper.insert(message);
        return R.success("发送成功");
    }
    
    @PutMapping("/read/{id}")
    public R<String> markRead(@PathVariable Long id) {
        Message message = messageMapper.selectById(id);
        if (message != null) {
            message.setIsRead(1);
            messageMapper.updateById(message);
        }
        return R.success("已读");
    }
    
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        messageMapper.deleteById(id);
        return R.success("删除成功");
    }
}
