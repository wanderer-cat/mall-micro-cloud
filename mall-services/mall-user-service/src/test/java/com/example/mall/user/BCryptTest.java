package com.example.mall.user;

import org.junit.jupiter.api.Test;
import org.mindrot.jbcrypt.BCrypt;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/9
 */
public class BCryptTest {
    @Test
    public void encrypt(){
        // 生成密码
        String hashpw = BCrypt.hashpw("123456",BCrypt.gensalt());
        System.out.println(hashpw);
    }
    @Test
    public void verify(){
        String hashpw = "$2a$10$lJ0N/j.ituAx6WeWj9KVMeX5a8xNXrNonxlPFyAJY2C6PxIghg8Um";
        // 验证密码
        boolean checkpw = BCrypt.checkpw("123456", hashpw);
        System.out.println(checkpw);
    }
}
