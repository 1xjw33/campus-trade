package com.campus.controller;

import com.campus.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {
        return userService.login(username, password);
    }

    @PostMapping("/register")
    public void register(@RequestParam String username,
                         @RequestParam String password) {
        userService.register(username, password);
    }
}