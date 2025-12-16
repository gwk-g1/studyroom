package cn.itcast.demo.project144.service;

import cn.itcast.demo.project144.pojo.PageBean;
import cn.itcast.demo.project144.pojo.Room;
import cn.itcast.demo.project144.pojo.User;

import java.util.List;

public interface RoomService {

    int addRoom(Room room);

    int delRoom(Integer id);

    int updateRoom(Room room);

    List<Room> findAllRooms();

    Room findRoomById(Integer id);

}

