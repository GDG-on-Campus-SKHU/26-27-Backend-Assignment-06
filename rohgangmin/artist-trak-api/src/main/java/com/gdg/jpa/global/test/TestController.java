package com.gdg.jpa.global.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/")
    public String test() {
        System.out.println("API 호출 성공!");

        return "아티스트들의 음원을 정리하는 API입니다";
    }
}
