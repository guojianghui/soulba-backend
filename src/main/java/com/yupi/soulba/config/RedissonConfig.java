package com.yupi.soulba.config;

import lombok.Data;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Redisson配置
 *
 * @author 过江辉 黄云杰
 */
@Configuration
@ConfigurationProperties(prefix = "spring.redis")
@Data
public class RedissonConfig {
    
    private String host;
    
    private String port;
    
    private int redissonDatabase;
    
    @Bean
    public RedissonClient redissonClient() {
        // 1.创建配置对象
        Config config = new Config();
        String redisAddress = String.format("redis://%s:%s", host, port);
        config.useSingleServer().setAddress(redisAddress).setDatabase(redissonDatabase);
        // 2.创建实例
        RedissonClient redisson = Redisson.create(config);
        return redisson;
    }
}
