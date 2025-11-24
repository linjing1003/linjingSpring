package com.example.linjingSpring.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class NameController {

    private static final String[] NAMES = {
        "张三", "李四", "王五", "赵六", "钱七",
        "孙八", "周九", "吴十", "郑十一", "王十二",
        "冯十三", "陈十四", "褚十五", "卫十六", "蒋十七",
        "沈十八", "韩十九", "杨二十", "朱二十一", "秦二十二"
    };

    private final Random random = new Random();

    @RequestMapping("/random-name")
    @ResponseBody
    public String getRandomName() {
        int index = random.nextInt(NAMES.length);
        return NAMES[index];
    }
}