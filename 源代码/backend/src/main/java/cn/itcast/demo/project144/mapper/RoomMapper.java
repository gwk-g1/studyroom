package cn.itcast.demo.project144.mapper;

import cn.itcast.demo.project144.pojo.Room;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RoomMapper {

    @Insert("insert into room values(null,#{name},#{status},#{address},#{roomImage})")
    int addRoom(Room room);
    @Delete("delete from room where id=#{id}")
    int delRoom(Integer id);
//    @Update("update room set name=#{roomname},status=#{status},address=#{address},room_image=#{roomImage} where id=#{id}")
    int updateRoom(Room room);
    @Select("select * from room where id=#{id}")
    Room findRoomById(Integer id);
    @Select("select * from room")
    List<Room> findAllRooms();


}
