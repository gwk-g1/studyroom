package cn.itcast.demo.project144.service.impl;

import cn.itcast.demo.project144.mapper.RoomMapper;
import cn.itcast.demo.project144.pojo.Room;
import cn.itcast.demo.project144.pojo.User;
import cn.itcast.demo.project144.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {
    @Autowired
    private RoomMapper roomMapper;
    @Override
    public int addRoom(Room room) {
        return roomMapper.addRoom(room);
    }

    @Override
    public Room findRoomById(Integer id) {
        return roomMapper.findRoomById(id);
    }
    @Override
    public List<Room> findAllRooms() {
        return roomMapper.findAllRooms();
    }

    @Override
    public int delRoom(Integer id) {
        return roomMapper.delRoom(id);
    }

    @Override
    public int updateRoom(Room room) {
        return roomMapper.updateRoom(room);
    }




}
