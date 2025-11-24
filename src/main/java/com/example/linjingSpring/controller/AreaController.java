package com.example.linjingSpring.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class AreaController {

    private static final String[] AREAS = {
        "东城区", "西城区", "朝阳区", "丰台区", "石景山区",
        "海淀区", "门头沟区", "房山区", "通州区", "顺义区",
        "昌平区", "大兴区", "怀柔区", "平谷区", "密云区",
        "延庆区"
    };

    private final Random random = new Random();

    @RequestMapping("/random-area")
    @ResponseBody
    public String getRandomArea() {
        int index = random.nextInt(AREAS.length);
        return AREAS[index];
    }
}