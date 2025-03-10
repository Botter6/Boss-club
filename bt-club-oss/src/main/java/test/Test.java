package test;

import java.time.ZonedDateTime;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: test
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-03-09:21:47
 * @Description: 描述
 * @Version: 1.0
 */
public class Test {
    public static void main(String[] args) {
        ZonedDateTime date = ZonedDateTime.parse("20250309T134417Z");
        System.out.println(date); // 检查是否抛出异常
    }
}