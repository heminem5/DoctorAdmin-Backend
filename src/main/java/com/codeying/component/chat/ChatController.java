package com.codeying.component.chat;

import com.codeying.component.ApiResult;
import com.codeying.component.utils.CommonUtils;
import com.codeying.controller.BaseController;
import com.codeying.entity.LoginUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/wechat")
public class ChatController extends BaseController {

    private static final String ROOM_ID = "service-room";
    private static final String ROOM_TYPE = "room";

    @Autowired
    private ChatService chatService;

    @GetMapping
    @ResponseBody
    public ApiResult chat() {
        LoginUser loginUser = getCurrentUser();
        if (loginUser == null) {
            return ApiResult.fail("尚未登陆！");
        }
        List<Chat> chats = chatService.getRoomChat(ROOM_ID);
        chatService.markRoomRead(ROOM_ID, loginUser.getId());
        return successData(chats);
    }

    @PostMapping
    @ResponseBody
    public ApiResult receiveAndSend(@RequestBody Map<String,String> map) {
        if (map == null || map.isEmpty()) {
            return ApiResult.fail("参数错误");
        }
        String action = map.get("action");
        String content = map.get("content");
        if (action == null) {
            return ApiResult.fail("参数错误");
        }
        if ("send".equals(action)) {
            return send(content);
        } else if ("receive".equals(action)) {
            return receive();
        } else if ("unread".equals(action)) {
            LoginUser loginUser = getCurrentUser();
            if (loginUser == null) {
                return ApiResult.fail("尚未登陆！");
            }
            int count = chatService.unreadRoomCount(ROOM_ID, loginUser.getId());
            return successData(count);
        }
        return success();
    }

    public ApiResult receive() {
        LoginUser loginUser = getCurrentUser();
        if (loginUser == null) {
            return ApiResult.fail("尚未登陆！");
        }
        List<Chat> chats = chatService.getRoomChat(ROOM_ID);
        chatService.markRoomRead(ROOM_ID, loginUser.getId());
        return ApiResult.successData(chats);
    }

    public ApiResult send(String content) {
        LoginUser loginUser = getCurrentUser();
        if (loginUser == null) {
            return ApiResult.fail("尚未登陆！");
        }
        Chat chat = new Chat();
        chat.setId(CommonUtils.newId());
        chat.setRid(ROOM_ID);
        chat.setRtype(ROOM_TYPE);
        chat.setSid(loginUser.getId());
        chat.setStype(loginUser.getRole());
        chat.setContent(content);
        chat.setCreatetime(new Date());
        chat.setFlag("N");
        chatService.save(chat);
        return ApiResult.success();
    }
}
