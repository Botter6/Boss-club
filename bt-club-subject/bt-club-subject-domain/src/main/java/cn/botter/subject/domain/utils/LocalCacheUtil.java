package cn.botter.subject.domain.utils;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.subject.application.utils
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-03-31:21:20
 * @Description: 这是一个使用googlecache工具的本地缓存工具
 * @Version: 1.0
 */
@Component
public class LocalCacheUtil<K,V> {

    private Cache<String,String> localCache = CacheBuilder.newBuilder() //这里新建一个构造类
            .maximumSize(5000)  // 设置最大缓存长度为5000，多大可能导致应用程序崩溃
            .expireAfterWrite(5, TimeUnit.MINUTES) //设置缓存时间为5min
            .build();

    public List<V> getResult(String cacheKey ,
                             Class<V> clazz ,
                             Function<String,List<V>> function) {
        List<V> result = new LinkedList<>();
        String content = localCache.getIfPresent(cacheKey);
        if (StringUtils.isNotBlank(content)){
            //当缓存存在
            result = JSON.parseArray(content, clazz);
        }else{
            //当缓存不存在 , 1.执行function函数 ， 2.将缓存存放在本地的缓存
            result = function.apply(content);
            if (CollectionUtils.isNotEmpty(result)){
                localCache.put(cacheKey, JSON.toJSONString(result));
            }
        }
        return result;
    }

    //使用一个map类型的getResult方法

    public Map<K,V> getMapResult(String cacheKey ,Class<V> clazz,
                            Function<String,Map<K,V>> function ){
        Map<K,V> result = new HashMap<>();
        String content = localCache.getIfPresent(cacheKey);
        if (StringUtils.isNotBlank(content)){
            result = (Map<K, V>) JSON.parseArray(content ,clazz);
        }
        else {
            result = function.apply(content);
            if (CollectionUtils.isNotEmpty(result)){
                localCache.put(cacheKey, JSON.toJSONString(result));
            }
        }
        return result;
    }
}
