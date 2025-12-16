package cn.itcast.demo.project144.service.impl;

import cn.itcast.demo.project144.mapper.UserMapper;
import cn.itcast.demo.project144.pojo.PageBean;
import cn.itcast.demo.project144.pojo.User;
import cn.itcast.demo.project144.service.UserService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;


    @Override
    public User login(User user) {

        return userMapper.getUserByUsernameAndPassword(user);
    }

    @Override
    public int addUser(User user) {
        return userMapper.addUser(user);
    }

    @Override
    public int delUser(Integer id) {
        return userMapper.delUser(id);
    }

    @Override
    public int updateUser(User user) {
        return userMapper.updateUser(user);
    }

    @Override
    public User findUserById(Integer id) {
        return userMapper.findUserById(id);
    }

    @Override
    public PageBean findAllUsers(Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<User> userList=userMapper.findAllUsers();
        Page<User> p = (Page<User>) userList;
        PageBean pageBean = new PageBean(p.getTotal(), p.getResult());
        return pageBean;
    }
}
