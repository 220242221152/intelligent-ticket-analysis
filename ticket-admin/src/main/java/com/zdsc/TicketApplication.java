package com.zdsc;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 智能工单分析系统启动类
 *
 * @author zdsc
 */
@SpringBootApplication
@MapperScan("com.zdsc.dao.mapper")
public class TicketApplication {

    public static void main(String[] args) {
        SpringApplication.run(TicketApplication.class, args);
        System.out.println("=================================");
        System.out.println("智能工单分析系统启动成功！");
        System.out.println("=================================");
    }
}
