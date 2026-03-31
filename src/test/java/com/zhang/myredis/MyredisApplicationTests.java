package com.zhang.myredis;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zhang.myredis.pojo.User;
import com.zhang.myredis.utils.RedisUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;


@SpringBootTest
class MyredisApplicationTests {

    @Autowired
    @Qualifier("redisTemplate")
    private RedisTemplate redisTemplate;

    @Autowired
    private RedisUtil redisUtil;

    @Test
    public void test02() {
        redisUtil.set("name", "xiaozhang");
        System.out.println(redisUtil.get("name"));
    }


    @Test
    void contextLoads() {

        //redisTemplate 操作不同的数据类型
        //opsForValue 操作字符串
        //opsForHash 操作 hash
        //opsForList 操作 list
        redisTemplate.opsForValue().set("name", "xieyawen");
        System.out.println(redisTemplate.opsForValue().get("name"));
    }

    @Test
    public void test01() throws JsonProcessingException {
        User user = new User("xyw", 18);
//        String JosnUser = new ObjectMapper().writeValueAsString(user);
        redisTemplate.opsForValue().set("user", user);
        System.out.println(redisTemplate.opsForValue().get("user"));
    }

}
