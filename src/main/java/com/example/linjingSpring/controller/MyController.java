package com.example.linjingSpring.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class MyController {

    @RequestMapping("/hello")
    @ResponseBody
    public String meth1() {
        String replace = UUID.randomUUID().toString().replace("-", "");
        return "你好 我在容器里:" + replace;
    }
}
