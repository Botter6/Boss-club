package cn.botter.subject.application.interceptor;

import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.subject.application.interceptor
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-03-30:19:59
 * @Description: 描述
 * @Version: 1.0
 */
@Configuration
public class FeignConfiguration {

    @Bean
    public RequestInterceptor requestInterceptor(){

        return new FeignRequestInterceptor();
    }
}
