package com.yupi.soulba.service;

import org.junit.jupiter.api.Test;
import org.redisson.api.RList;
import org.redisson.api.RedissonClient;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.ArrayList;

@SpringBootTest
public class RedissonTest {
    
    @Resource
    private RedissonClient redissonClient;
    
    @Test
    void redissonTest() {
        // list 数据存本地 JVM
        ArrayList<String> list = new ArrayList<>();
        list.add("yupi");
        System.out.println("list:" + list.get(0));
//        list.remove(0);
        
        //rlist 数据存redis
        RList<String> rlist = redissonClient.getList("test-list");
        rlist.add("yupi");
        System.out.println("rlist:" + rlist.get(0));
//        rlist.remove(0);

        // map
        
        // set
        
        // stack
    }
}
