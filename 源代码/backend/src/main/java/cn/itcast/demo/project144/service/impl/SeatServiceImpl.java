package cn.itcast.demo.project144.service.impl;

import cn.itcast.demo.project144.mapper.SeatMapper;
import cn.itcast.demo.project144.pojo.PageBean;
import cn.itcast.demo.project144.pojo.Record;
import cn.itcast.demo.project144.pojo.Seat;
import cn.itcast.demo.project144.pojo.SeatHelp;
import cn.itcast.demo.project144.pojo.User;
import cn.itcast.demo.project144.service.RecordService;
import cn.itcast.demo.project144.service.SeatService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class SeatServiceImpl implements SeatService {
    @Autowired
    private SeatMapper seatMapper;
    @Autowired
    private RecordService recordService;
    @Override
    public List<Seat> findSeatListByRoomId(Integer roomId) {
        return seatMapper.findSeatListByRoomId(roomId);
    }
    @Override
    public List<SeatHelp> findSeatHelpListByRoomId(Integer roomId) {
        List<Seat> seatList = seatMapper.findSeatListByRoomId(roomId);
        List<SeatHelp> seatHelpList=new ArrayList<>();
        SeatHelp seatHelp;
        for (Seat seat : seatList) {
            List<Record> recordList = recordService.findRecordsBySeatId(seat.getId());
            seatHelp=new SeatHelp(seat.getId(),seat.getRoomId(),seat.getPosition(),seat.getStatus(),recordList);
            seatHelpList.add(seatHelp);
        }
        return seatHelpList;
    }
    @Override
    public int addSeat(Seat seat) {
        return seatMapper.addSeat(seat);
    }

    @Override
    public int updateSeat(Seat seat) {
        return seatMapper.updateSeat(seat);
    }

    @Override
    public int delSeat(Integer id) {
        return seatMapper.delSeat(id);
    }


}
