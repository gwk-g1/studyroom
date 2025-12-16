package cn.itcast.demo.project144.controller;

import cn.itcast.demo.project144.pojo.Result;
import cn.itcast.demo.project144.pojo.User;
import cn.itcast.demo.project144.pojo.UserAndToken;
import cn.itcast.demo.project144.service.UserService;
import cn.itcast.demo.project144.utils.JwtUtil;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class LoginController {
    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public Result login(@RequestBody User user){
        User u=userService.login(user);
        if(u!=null){
            log.info("登录成功");
            String token = JwtUtil.createToken(u.getUsername());
            UserAndToken userAndToken = new UserAndToken(u, token);
            return Result.success(userAndToken);
        }else {
            log.info("登录失败");
            return Result.error("账号或密码错误");
        }
    }
    @PostMapping("/register")
    public Result register(@RequestBody User user){
        int i = userService.addUser(user);
        if(i>0){
            log.info("注册成功");
            return Result.success();
        }else {
            log.info("注册失败");
            return Result.error("注册失败");
        }
    }

}
