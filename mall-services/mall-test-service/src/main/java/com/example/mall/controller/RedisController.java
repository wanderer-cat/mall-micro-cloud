package com.example.mall.controller;

import com.example.mall.common.util.JsonUtils;
import com.example.mall.common.util.vo.Result;
import com.example.mall.domain.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.BoundHashOperations;
import org.springframework.data.redis.core.BoundValueOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/4
 */
@RestController
@RequestMapping("/test/redis")
public class RedisController {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    /**
     * 使用 opsForValue 存储字符串
     * 特点：每次操作都需要指定完整的 Key
     */
    @GetMapping("/string/opsFor")
    public Result<String> stringExampleWithOpsFor(String key, String value) {
        // 存储（带过期时间）
        String refreshkey="refresh:"+key;
        redisTemplate.opsForValue().set(refreshkey,value ,30, TimeUnit.MINUTES);
        // 获取
        String token = (String) redisTemplate.opsForValue().get(refreshkey);
        return Result.success(token);
    }

    /**
     * 使用 boundValueOps 存储字符串
     * 特点：先绑定 Key，后续操作无需重复指定 Key
     * 适用场景：对同一个 Key 进行多次操作的场景
     */
    @GetMapping("/string/bound")
    public Result<String> stringExampleWithBound(String key, String value) {
        // 1. 绑定 Key，获得 BoundValueOperations 对象
        String refreshkey="refresh:"+key;
        BoundValueOperations<String, Object> boundOps = redisTemplate.boundValueOps(refreshkey);
        // 2. 存储（带过期时间）
        boundOps.set( value, 30, TimeUnit.MINUTES);
        // 3. 获取
        String token = (String) boundOps.get();
        return Result.success(token);
    }
    @PostMapping("/hashSet/save")
    public Result save(@RequestBody UserDTO userDTO) {
        String key = "user:" + userDTO.getId();
        // 使用 Hash 存储对象属性，方便单独更新某个字段
        Map<String, Object> map = new HashMap<>();
        map.put("name", userDTO.getName());
        map.put("age", userDTO.getAge());
        map.put("email", userDTO.getEmail());
        redisTemplate.opsForHash().putAll(key, map);
        // 设置整个 Hash 的过期时间
        redisTemplate.expire(key, 1, TimeUnit.HOURS);
        return Result.success();
    }
    @GetMapping("/hashSet/get")
    public UserDTO get(String key) {
        String userKey = "user:" + key;
        // 获取整个 Hash 的所有字段和值
        Map<Object, Object> map = redisTemplate.opsForHash().entries(userKey);
        map.put("id", key);
        return JsonUtils.toObj(JsonUtils.toJson(map),UserDTO.class);
    }
    @PostMapping("/hashSet/bound")
    public Result boundHashSetSave(@RequestBody UserDTO userDTO) {
        String key = "user:" + userDTO.getId();
        BoundHashOperations<String, Object, Object> hashOperations = redisTemplate.boundHashOps(key);
//        boundOps.put("name", userDTO.getName());
//        boundOps.put("age", userDTO.getAge());
//        boundOps.put("email", userDTO.getEmail());
        // 使用 Hash 存储对象属性，方便单独更新某个字段
        Map<String, Object> map = new HashMap<>();
        map.put("name", userDTO.getName());
        map.put("age", userDTO.getAge());
        map.put("email", userDTO.getEmail());
       hashOperations.putAll(map);
        // 设置整个 Hash 的过期时间
        redisTemplate.expire(key, 1, TimeUnit.HOURS);
        return Result.success();
    }

    @GetMapping("/hashSet/bound")
    public UserDTO boundHashSetGet(String key) {
        String userKey = "user:" + key;
        BoundHashOperations<String, Object, Object> hashOperations = redisTemplate.boundHashOps(userKey);
        // 获取整个 Hash 的所有字段和值
        Map<Object, Object> map = hashOperations.entries();
        map.put("id", key);
        return JsonUtils.toObj(JsonUtils.toJson(map),UserDTO.class);
    }
}
