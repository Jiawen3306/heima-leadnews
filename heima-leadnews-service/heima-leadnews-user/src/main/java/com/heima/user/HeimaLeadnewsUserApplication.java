package com.heima.user;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(exclude = {
    KafkaAutoConfiguration.class,
    HibernateJpaAutoConfiguration.class,
})
@MapperScan("com.heima.user.mapper")
public class HeimaLeadnewsUserApplication {

    public static void main(String[] args) {
        SpringApplication.run(HeimaLeadnewsUserApplication.class, args);
    }

}
