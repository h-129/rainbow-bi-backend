package com.okcl.rainbowbibackend;

import org.dromara.x.file.storage.spring.EnableFileStorage;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableFileStorage
@EnableAspectJAutoProxy(exposeProxy = true) // 开启AOP
@MapperScan("com.okcl.rainbowbibackend.mapper")
@ConfigurationPropertiesScan("com.okcl.rainbowbibackend.properties")// 开启属性扫描
public class UserCenterServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserCenterServerApplication.class, args);
    }

}
