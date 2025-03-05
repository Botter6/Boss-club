package cn.botter.subject;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("cn.botter")
//@MapperScan("cn.botter.")
//@MapperScan(basePackages={"com.xxx.**.mapper","com.xxx.**.dao"})
@MapperScan(basePackages = {"cn.botter.**.mapper"})
//@MapperScan("cn.botter.subject.infra.basic.mapper")
public class ApplicationStarter {

    public static void main(String[] args) {
        SpringApplication.run(ApplicationStarter.class,args);
    }
}
