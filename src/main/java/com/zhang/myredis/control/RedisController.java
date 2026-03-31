package com.zhang.myredis.control;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class RedisController {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @GetMapping("/set")
    public String set() {
        redisTemplate.opsForValue().set("name", "sentinel-test");
        redisTemplate.opsForValue().set("age", "131313");
        return "写入成功：" + redisTemplate.opsForValue().get("age");
    }

    @GetMapping("/setBatch")
    public String setBatch() {
        // 1. 把所有 key-value 放进 Map
        Map<String, String> dataMap = new HashMap<>();
        dataMap.put("name", "张家乐");
        dataMap.put("age", "24");
        dataMap.put("city", "邵阳");
        dataMap.put("job", "Java开发");

        // 2. 批量写入 Redis（原子操作，要么全成功，要么全失败）
        redisTemplate.opsForValue().multiSet(dataMap);

        // 3. 批量读取验证
        List<String> keys = Arrays.asList("name", "age", "city", "job");
        List<String> values = redisTemplate.opsForValue().multiGet(keys);

        return "批量写入成功：<br/>"
                + "name: " + values.get(0) + "<br/>"
                + "age: " + values.get(1) + "<br/>"
                + "city: " + values.get(2) + "<br/>"
                + "job: " + values.get(3);
    }


    @GetMapping("/get")
    public String get() {
        return "读取结果：" + redisTemplate.opsForValue().get("name");
    }
}