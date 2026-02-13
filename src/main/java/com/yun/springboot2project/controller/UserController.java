package com.yun.springboot2project.controller;


import com.yun.springboot2project.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "测试接口") // Swagger 分组
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;



    @ApiOperation(value = "根据ID查询用户", notes = "提供用户ID查询用户信息")
    @GetMapping
    public String getUser() {
        return userService.getById(1).toString();
    }

}
