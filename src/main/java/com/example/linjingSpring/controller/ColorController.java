package com.example.linjingSpring.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class ColorController {

    private static final String[] COLORS = {
        "红色", "橙色", "黄色", "绿色", "青色",
        "蓝色", "紫色", "粉色", "黑色", "白色",
        "灰色", "棕色", "金色", "银色", "彩虹色"
    };

    private final Random random = new Random();

    @RequestMapping("/random-color")
    @ResponseBody
    public String getRandomColor() {
        int index = random.nextInt(COLORS.length);
        return COLORS[index];
    }
}