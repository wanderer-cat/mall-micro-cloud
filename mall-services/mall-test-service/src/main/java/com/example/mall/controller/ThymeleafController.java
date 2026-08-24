package com.example.mall.controller;

import com.example.mall.domain.dto.UserDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/6/22
 */
@Controller
public class ThymeleafController {
    @GetMapping("/th/demo")
    public String demo(ModelMap model) {
    //用于封装模板引擎的数据
    model.put("name","张三");
    model.put("age",18);
    List<UserDTO>users=new ArrayList<>();
    users.add(new UserDTO(1l,"张三",18,"<EMAIL>"));
    users.add(new UserDTO(2l,"李四",19,"<EMAIL>"));
    model.put("users",users);
  //跳转到templates下的demo.html
        return "demo";
    }
}
