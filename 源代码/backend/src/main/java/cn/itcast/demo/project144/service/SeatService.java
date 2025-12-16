package cn.itcast.demo.project144.service;

import cn.itcast.demo.project144.pojo.PageBean;
import cn.itcast.demo.project144.pojo.Seat;
import cn.itcast.demo.project144.pojo.SeatHelp;

import java.util.List;

public interface SeatService {
    List<Seat> findSeatListByRoomId(Integer roomId);

    int addSeat(Seat seat);

    int updateSeat(Seat seat);

    int delSeat(Integer id);

    List<SeatHelp> findSeatHelpListByRoomId(Integer roomId);
}
