package cn.botter.gateway;

import javafx.application.Application;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.gateway
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-03-14:11:02
 * @Description: 描述
 * @Version: 1.0
 */

@SpringBootApplication
@ComponentScan("cn.botter")
public class GatewayStart {
    public static void main(String[] args) {
        SpringApplication.run(GatewayStart.class);
    }
}
