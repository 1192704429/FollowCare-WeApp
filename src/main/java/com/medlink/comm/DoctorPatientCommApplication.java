package com.medlink.comm;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * @author wuming
 * @description: 医患通小程序服务端启动入口
 */
@SpringBootApplication
@Slf4j
@MapperScan("com.medlink.comm.**.mapper")
@EnableScheduling
public class DoctorPatientCommApplication {

    public static void main(String[] args) {
        SpringApplication.run(DoctorPatientCommApplication.class, args);
        log.info("JAVA后端服务启动成功！！！！！！");
    }

}
