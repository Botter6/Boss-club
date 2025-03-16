package cn.botter.gateway.auth;

import cn.botter.gateway.redis.RedisUtil;
import cn.dev33.satoken.stp.StpInterface;
import com.alibaba.nacos.api.utils.StringUtils;
import com.google.gson.Gson;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * 自定义权限验证接口扩展 
 */
@Component
public class StpInterfaceImpl implements StpInterface {
    @Resource
    private RedisUtil redisUtil;

    private String authPermissionPrefix = "auth.permission";
    private String authRolePrefix = "auth.role";
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        // 返回此 loginId 拥有的权限列表
        //        1.直接跟数据库交互
        //        2.redis缓存
        //        3.redis没有的话去微服务中获取

        //这里我们选择第二种使用redis做缓存
        return getAuth(loginId.toString(),authPermissionPrefix);

    }

    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        // 返回此 loginId 拥有的角色列表
        return getAuth(loginId.toString(),authRolePrefix);
    }

    public List<String> getAuth(String loginId , String prefix){
        //从redis中新建key
        String authKey = redisUtil.buildKey(prefix,loginId.toString());
        //获取key的value
        String authValue = redisUtil.get(authKey);
        if (StringUtils.isBlank(authValue)){
            return Collections.emptyList();
        }
        List<String> list = new Gson().fromJson(authValue, List.class);
        return list;
    }
}
