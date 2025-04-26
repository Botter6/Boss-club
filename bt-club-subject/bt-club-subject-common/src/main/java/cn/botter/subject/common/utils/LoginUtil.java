package cn.botter.subject.common.utils;

import cn.botter.subject.common.context.LoginContext;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.subject.application.utils
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-03-29:21:44
 * @Description: 这是一个用户登录util，将本地线程下中的LoginContext拿出来
 * @Version: 1.0
 */
public class LoginUtil {
    public static String getLoginId(){
        return LoginContext.getLoginId();
    }
    public static String getLoginId(String key){
        return LoginContext.get(key).toString();
    }
}
