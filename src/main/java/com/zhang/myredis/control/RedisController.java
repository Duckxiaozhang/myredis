package com.zhang.myredis.control;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
public class RedisController {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @GetMapping("/set")
    public String set() {
        redisTemplate.opsForValue().set("name", "sentinel-test");
        return "写入成功：" + redisTemplate.opsForValue().get("name");
    }

    @GetMapping("/get")
    public String get() {
        return "读取结果：" + redisTemplate.opsForValue().get("name");
    }
}