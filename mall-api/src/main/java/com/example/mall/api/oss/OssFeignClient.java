package com.example.mall.api.oss;

import com.example.mall.common.util.vo.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/23
 */
@FeignClient(name = "mall-oss-service",
              contextId = "oss-feign"

)


public interface OssFeignClient {
    @PostMapping("/oss/uploadByte")
    Result<String> uploadByte(
            @RequestBody byte[] fileBytes,
            @RequestParam("fileName") String fileName,
            @RequestParam("contentType") String contentType,
            @RequestParam(defaultValue = "file",name = "dir") String dir
    );
}
