package cn.botter.auth;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("cn.botter")
@MapperScan(basePackages = {"cn.botter.**.mapper"})
public class AuthStarter {

    public static void main(String[] args) {
        SpringApplication.run(AuthStarter.class,args);
    }
}
