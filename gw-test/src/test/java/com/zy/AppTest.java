package com.zy;

import com.zy.util.AesUtil;
import com.zy.util.EncryptUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class AppTest {
    @Test
    void contextLoads() throws Exception {
        String input = "abc";
        String abc = EncryptUtil.encrypt(input);
        log.info(abc);
        System.out.println(abc);
        abc = EncryptUtil.decrypt(abc);
        log.info(abc);
        System.out.println(abc);

        for (int i = 0; i < 5; i++) {
            String k = AesUtil.generateKey();
            System.out.println(k);
            abc = AesUtil.encrypt(input);
            System.out.println(abc);
            abc = AesUtil.decrypt(abc);
            System.out.println(abc);
        }
    }
}
