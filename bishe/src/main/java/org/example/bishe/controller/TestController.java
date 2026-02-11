package org.example.bishe.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {
    @RequestMapping("/test")
    public String test(@RequestParam String name){
        return "hello world1"+ name;
    }
}
