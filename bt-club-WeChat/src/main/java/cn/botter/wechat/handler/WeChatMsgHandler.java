package cn.botter.wechat.handler;

import java.util.Map;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.wechat.handler
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-03-21:22:23
 * @Description: 描述
 * @Version: 1.0
 */
public interface WeChatMsgHandler {
    WeChatMsgTypeEnum getMsgType();

    String dealMsg(Map<String, String> msgType);

}
