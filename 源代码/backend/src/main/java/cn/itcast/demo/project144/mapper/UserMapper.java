package cn.itcast.demo.project144.mapper;

import cn.itcast.demo.project144.pojo.User;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("select * from user where username=#{username} and password=#{password}")
    User getUserByUsernameAndPassword(User user);
    @Insert("insert into user values(null,#{username},#{password},#{role},#{className})")
    int addUser(User user);
    @Delete("delete from user where id=#{id}")
    int delUser(Integer id);
//    @Update("update user set username=#{username},password=#{password},role=#{role},class_name=#{className} where id=#{id}")
    int updateUser(User user);
    @Select("select * from user where id=#{id}")
    User findUserById(Integer id);
    @Select("select * from user")
    List<User> findAllUsers();
}
