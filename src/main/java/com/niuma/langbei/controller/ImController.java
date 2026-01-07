package com.niuma.langbei.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.niuma.langbei.common.BaseResponse;
import com.niuma.langbei.common.ErrorCode;
import com.niuma.langbei.common.ResultUtils;
import com.niuma.langbei.exception.BusinessException;
import com.niuma.langbei.model.domain.Im;
import com.niuma.langbei.model.domain.User;
import com.niuma.langbei.service.ImService;
import com.niuma.langbei.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 即时通讯控制器
 * @since 2023-02-09
 */
@RestController
@RequestMapping("/im")
@CrossOrigin(origins = {"https://hb.dogbin.vip/"}, allowCredentials = "true")
public class ImController {

    @Resource
    private ImService imService;

    @Resource
    private UserService userService;

    /**
     * 获取与某用户的私聊记录
     * @param targetUserId 目标用户ID
     * @param request HTTP请求
     * @return 私聊消息列表
     */
    @GetMapping("/private/{targetUserId}")
    public BaseResponse<List<Im>> getPrivateChat(
            @PathVariable Long targetUserId,
            HttpServletRequest request) {
        
        if (targetUserId == null || targetUserId <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户ID不合法");
        }
        
        User loginUser = userService.getLoginUser(request);
        Long myId = loginUser.getId();
        
        // 查询条件：(我发给他的) OR (他发给我的)
        QueryWrapper<Im> queryWrapper = new QueryWrapper<>();
        queryWrapper.and(w -> 
            w.eq("uid", myId).eq("toId", targetUserId)
             .or()
             .eq("uid", targetUserId).eq("toId", myId)
        );
        queryWrapper.orderByAsc("createTime");
        
        List<Im> messages = imService.list(queryWrapper);
        return ResultUtils.success(messages);
    }

    /**
     * 撤回消息
     * @param messageId 消息ID
     * @param request HTTP请求
     * @return 撤回结果
     */
    @PostMapping("/recall/{messageId}")
    public BaseResponse<Boolean> recallMessage(
            @PathVariable Long messageId,
            HttpServletRequest request) {
        
        if (messageId == null || messageId <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "消息ID不合法");
        }
        
        User loginUser = userService.getLoginUser(request);
        Long myId = loginUser.getId();
        
        // 查询消息是否存在
        Im message = imService.getById(messageId);
        if (message == null) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "消息不存在");
        }
        
        // 校验是否是自己发的消息
        if (!message.getUid().equals(myId)) {
            throw new BusinessException(ErrorCode.NO_AUTH, "只能撤回自己的消息");
        }
        
        // 校验是否已经撤回
        if (message.getIsRecall() != null && message.getIsRecall() == 1) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "消息已经撤回");
        }
        
        // 执行撤回
        message.setIsRecall(1);
        boolean result = imService.updateById(message);
        
        return ResultUtils.success(result);
    }
}
