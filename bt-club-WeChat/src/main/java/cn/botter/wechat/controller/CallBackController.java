package cn.botter.wechat.controller;


import cn.botter.wechat.handler.WeChatMsgHandler;
import cn.botter.wechat.handler.WechatMsgFactory;
import cn.botter.wechat.utils.MessageUtil;
import cn.botter.wechat.utils.SHA1;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Objects;

@RestController
@Slf4j
public class CallBackController {

    private static final String token = "adwidhaidwoaid";
    private static final String AppSecret = "baa450dd50867a5c58d8ca630889e18a";

    @Resource
    private WechatMsgFactory wechatMsgFactory;


    @RequestMapping("/test")
    public String test() {
        return "hello world";
    }

    /**
     * 回调消息校验
     */
    @GetMapping("callback")
    public String callback(@RequestParam("signature") String signature,
                           @RequestParam("timestamp") String timestamp,
                           @RequestParam("nonce") String nonce,
                           @RequestParam("echostr") String echostr) {
        log.info("get验签请求参数：signature:{}，timestamp:{}，nonce:{}，echostr:{}",
                signature, timestamp, nonce, echostr);
        String shaStr = SHA1.getSHA1(token, timestamp, nonce, "");
        if (signature.equals(shaStr)) {
            return echostr;
        }
        return "unknown";
    }

    @PostMapping(value = "callback", produces = "application/xml;charset=UTF-8")
    public String callback(
            @RequestBody String requestBody,
            @RequestParam("signature") String signature,
            @RequestParam("timestamp") String timestamp,
            @RequestParam("nonce") String nonce,
            @RequestParam(value = "msg_signature", required = false) String msgSignature) {

        log.info("接收到微信消息：requestBody：{}", requestBody);
        Map<String, String> msg = MessageUtil.parseXml(requestBody);
        String msgType = msg.get("MsgType") == null ? "" : msg.get("MsgType");
        String event = msg.get("Event") == null ? "" : msg.get("Event");
        StringBuilder sb = new StringBuilder(msgType);
        if (!StringUtils.isEmpty(event)) {
            sb.append(".").append(event);
        }
        String msgTypeKey = sb.toString();
        WeChatMsgHandler weChatMsgHandler = wechatMsgFactory.getWeChatMsgHandler(msgTypeKey);
        if (Objects.isNull(weChatMsgHandler)) {
            return "unknown message type!!!";
        }
        String replyContent = weChatMsgHandler.dealMsg(msg);
        return replyContent;
    }
}