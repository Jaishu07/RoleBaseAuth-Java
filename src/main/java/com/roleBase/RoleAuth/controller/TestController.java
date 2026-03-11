package com.roleBase.RoleAuth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/public/hello")
    public String publicApi() {
        return "Public API";
    }

    @GetMapping("/user/dashboard")
    public String userApi() {
        return "User Dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminApi() {
        return "Admin Dashboard";
    }

}