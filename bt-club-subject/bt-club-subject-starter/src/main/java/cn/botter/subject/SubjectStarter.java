package cn.botter.subject;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.thymeleaf.ThymeleafAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

//@SpringBootApplication
@SpringBootApplication(exclude = ThymeleafAutoConfiguration.class)
@ComponentScan("cn.botter")
@MapperScan(basePackages = {"cn.botter.**.mapper"})
public class SubjectStarter {

    public static void main(String[] args) {
        SpringApplication.run(SubjectStarter.class,args);
    }
}
