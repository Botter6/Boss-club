package cn.botter.subject;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

//@SpringBootApplication
@SpringBootApplication()
@ComponentScan("cn.botter")
@MapperScan(basePackages = {"cn.botter.**.mapper"})
@EnableFeignClients(basePackages = "cn.botter")
public class SubjectStarter {

    public static void main(String[] args) {
        SpringApplication.run(SubjectStarter.class,args);
    }
}
