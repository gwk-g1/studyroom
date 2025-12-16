package cn.itcast.demo.project144.controller;

import cn.itcast.demo.project144.pojo.PageBean;
import cn.itcast.demo.project144.pojo.Result;
import cn.itcast.demo.project144.pojo.User;
import cn.itcast.demo.project144.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping
    public Result addUser(@RequestBody User user){//注册会用到，这里的逻辑最好包含短信验证码
        int i=userService.addUser(user);
        if(i>0) return  Result.success();
        return Result.error("");
    }
    @DeleteMapping("/{id}")
    public Result delUser(@PathVariable Integer id){
        int i=userService.delUser(id);
        if(i>0) return Result.success();
        return Result.error("");
    }
    @PutMapping
    public Result updateUser(@RequestBody User user){
        int i=userService.updateUser(user);
        if(i>0) return  Result.success();
        return Result.error("");
    }
    @GetMapping("/{id}")
    public Result findUserById(@PathVariable Integer id){
        User u=userService.findUserById(id);
        if(u!=null) return Result.success(u);
        return Result.error("");
    }
    @GetMapping
    public Result findAllUsers(@RequestParam(defaultValue = "1") Integer page,
                               @RequestParam(defaultValue = "10") Integer pageSize){
        PageBean pageBean= userService.findAllUsers(page,pageSize);
        return Result.success(pageBean);
    }



}
