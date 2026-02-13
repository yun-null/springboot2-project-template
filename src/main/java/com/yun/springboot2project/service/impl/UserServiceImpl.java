package com.yun.springboot2project.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yun.springboot2project.domain.User;
import com.yun.springboot2project.service.UserService;
import com.yun.springboot2project.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService {

}




