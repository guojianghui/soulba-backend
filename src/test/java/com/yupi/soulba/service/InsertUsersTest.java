package com.yupi.soulba.service;

import com.yupi.soulba.mapper.UserMapper;
import com.yupi.soulba.model.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.StopWatch;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@SpringBootTest
public class InsertUsersTest {

    @Resource
    private UserMapper userMapper;
    
    @Resource
    private UserService userService;
    
    /**
     * 批量插入用户
     */
    @Test
    public void doInsertUsers(){
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        final int INSERT_NUM = 100000;
        List<User> userList = new ArrayList<>();
        for (int i = 0; i < INSERT_NUM; i++) {
            User user = new User();
            user.setUsername("假果酱");
            user.setUserAccount("fakeGuojiang");
            user.setAvatarUrl("https://www.keaitupian.cn/cjpic/frombd/0/253/3498215567/1247959937.jpg");
            user.setGender(0);
            user.setUserPassword("b0dd3697a192885d7c055db46155b26a");
            user.setPhone("111222333444");
            user.setEmail("444333222111");
            user.setTags("[]");
            user.setUserStatus(0);
            user.setUserRole(0);
            user.setPlanetCode("11111111");
            userList.add(user);
        }
        userService.saveBatch(userList,10000);
        stopWatch.stop();
        System.out.println(stopWatch.getTotalTimeMillis());
    }

    /**
     * 并发批量插入用户
     */
    @Test
    public void doConcurrencyInsertUsers(){
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        //分二十组
        int bathSize = 5000;
        List<CompletableFuture<Void>> futureList = new ArrayList<>();
        int j = 0; 
        for (int i = 0; i < 20; i++) {
            List<User> userList = Collections.synchronizedList(new ArrayList<>());
            while(true){
                j++;
                User user = new User();
                user.setUsername("假果酱");
                user.setUserAccount("fakeGuojiang");
                user.setAvatarUrl("https://www.keaitupian.cn/cjpic/frombd/0/253/3498215567/1247959937.jpg");
                user.setGender(0);
                user.setUserPassword("b0dd3697a192885d7c055db46155b26a");
                user.setPhone("111222333444");
                user.setEmail("444333222111");
                user.setTags("[]");
                user.setUserStatus(0);
                user.setUserRole(0);
                user.setPlanetCode("11111111");
                userList.add(user);
                if(j % bathSize == 0){
                    break;
                }
            }
            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                System.out.println("ThreadName: " + Thread.currentThread().getName());
                userService.saveBatch(userList, bathSize);
            });
            futureList.add(future);
        }
        CompletableFuture.allOf(futureList.toArray(new CompletableFuture[]{})).join();
        stopWatch.stop();
        System.out.println(stopWatch.getTotalTimeMillis());
    }
}
