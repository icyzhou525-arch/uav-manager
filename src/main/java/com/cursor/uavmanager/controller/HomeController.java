package com.cursor.uavmanager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** 首页：访问根路径时重定向到无人机列表。 */
@Controller
public class HomeController {

    /** GET / 映射，返回 redirect 到 /drones。 */
    @GetMapping("/")
    public String home() {
        return "redirect:/drones";
    }
}
