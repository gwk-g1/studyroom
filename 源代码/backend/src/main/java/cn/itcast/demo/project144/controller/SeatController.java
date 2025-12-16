package cn.itcast.demo.project144.controller;

import cn.itcast.demo.project144.pojo.*;
import cn.itcast.demo.project144.service.SeatService;
import cn.itcast.demo.project144.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/seat")
public class SeatController {
    @Autowired
    private SeatService seatService;
    @GetMapping("/{roomId}")
    public Result findSeatListByRoomId(@PathVariable Integer roomId) {
        List<Seat> seatList= seatService.findSeatListByRoomId(roomId);
        return Result.success(seatList);
    }
    @GetMapping("/seathelp/{roomId}")
    public Result findSeatHelpListByRoomId(@PathVariable Integer roomId) {
        List<SeatHelp> seatHelpList= seatService.findSeatHelpListByRoomId(roomId);
        return Result.success(seatHelpList);
    }
    @PostMapping
    public Result addSeat(@RequestBody Seat seat) {
        int i=seatService.addSeat(seat);
        if (i > 0) return Result.success();
        return Result.error("");
    }
    @PutMapping
    public Result updateSeat(@RequestBody Seat seat)  {
        int i=seatService.updateSeat(seat);
        if (i > 0) return Result.success();
        return Result.error("");
    }
    @DeleteMapping("/{id}")
    public Result delSeat(@PathVariable Integer id) {
        int i = seatService.delSeat(id);
        if (i > 0) return Result.success();
        return Result.error("");
    }
}
