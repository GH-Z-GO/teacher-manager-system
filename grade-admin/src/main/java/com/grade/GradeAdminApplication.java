package com.grade;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 学生成绩分析系统启动类
 */
@SpringBootApplication
@MapperScan("com.grade.mapper")
public class GradeAdminApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(GradeAdminApplication.class, args);
        System.out.println("========================================");
        System.out.println("学生成绩分析系统启动成功!");
        System.out.println("Swagger文档: http://localhost:8080/swagger-ui/");
        System.out.println("========================================");
    }
}
