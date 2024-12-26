package com.yupi.soulba;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.DigestUtils;

import java.security.NoSuchAlgorithmException;

/**
 * 启动类测试
 *
 * @author 过江辉、黄云杰
 */
@SpringBootTest
class UserCenterApplicationTests {
    
    @Test
    void testDigest() throws NoSuchAlgorithmException {
        String newPassword = DigestUtils.md5DigestAsHex(("abcd" + "mypassword").getBytes());
        System.out.println(newPassword);
    }
    
    @Test
    void contextLoads() {

    }
}