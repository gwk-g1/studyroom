package cn.itcast.demo.project144.service;

import cn.itcast.demo.project144.pojo.PageBean;
import cn.itcast.demo.project144.pojo.User;

import java.util.List;

public interface UserService {

    User login(User user);

    int addUser(User user);

    int delUser(Integer id);

    int updateUser(User user);

    User findUserById(Integer id);

    PageBean findAllUsers(Integer page, Integer pageSize);
}
