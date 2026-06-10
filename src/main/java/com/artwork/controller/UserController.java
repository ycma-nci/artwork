package com.artwork.controller;

import com.artwork.dto.ApiResponse;
import com.artwork.dto.UserLoginReq;
import com.artwork.dto.UserRegisterReq;
import com.artwork.entity.User;
import com.artwork.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "用户管理", description = "用户注册、登录相关接口")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public ApiResponse<Void> register(@Valid @RequestBody UserRegisterReq req) {
        userService.register(req.getUsername(), req.getPassword());
        return ApiResponse.created(null);
    }

    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public ApiResponse<User> login(@Valid @RequestBody UserLoginReq req) {
        User user = userService.login(req.getUsername(), req.getPassword());
        return ApiResponse.success(user);
    }

    @Operation(summary = "获取用户信息")
    @GetMapping("/{userId}")
    public ApiResponse<User> getUser(@PathVariable Long userId) {
        User user = userService.getById(userId);
        return ApiResponse.success(user);
    }
}
