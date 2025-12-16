package cn.itcast.demo.project144.mapper;

import cn.itcast.demo.project144.pojo.User;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
//@MybatisTest
class UserMapperTest {
    @Autowired
    private UserMapper userMapper;
    @Test
    void findUserById() {
        System.out.println(1);
    }

    @Test
    void findAllUsers() {
        List<User> allUsers = userMapper.findAllUsers();
        System.out.println(allUsers);
    }

}