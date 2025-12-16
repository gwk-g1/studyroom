package cn.itcast.demo.project144.controller;

import cn.itcast.demo.project144.pojo.Result;
import cn.itcast.demo.project144.pojo.Room;
import cn.itcast.demo.project144.pojo.User;
import cn.itcast.demo.project144.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

@RestController
@RequestMapping("/room")
public class RoomController {
    @Autowired
    private RoomService roomService;

    @GetMapping("/{id}")
    public Result findRoomById(@PathVariable Integer id) {
        Room room = roomService.findRoomById(id);
        if (room != null) return Result.success(room);
        return Result.error("");
    }

    @GetMapping
    public Result findAllRooms() {
        List<Room> roomList = roomService.findAllRooms();
        for (Room room : roomList) {
            if (room.getRoomImage()!=null){
                String base64Prefix = "data:" + "image/png" + ";base64,";
                // 将字节数组编码为Base64字符串
                String base64Data = Base64.getEncoder().encodeToString(room.getRoomImage());
                room.setImageBase64(base64Prefix + base64Data);
            }
        }
        if (!roomList.isEmpty()) return Result.success(roomList);
        return Result.error("");
    }

    @PostMapping
    public Result addRoom(@RequestPart Room room, @RequestPart(value = "roomImage", required = false) MultipartFile multipartFile) throws IOException {
        room.setRoomImage(multipartFile.getBytes());
        int i = roomService.addRoom(room);
        System.out.println(i);
        if (i > 0) return Result.success();
        return Result.error("");
    }


    @DeleteMapping("/{id}")
    public Result delRoom(@PathVariable Integer id) {
        int i = roomService.delRoom(id);
        if (i > 0) return Result.success();
        return Result.error("");
    }

//    @PutMapping
//    public Result updateRoom(@RequestPart Room room, @RequestPart(value = "roomImage", required = false) MultipartFile multipartFile) throws IOException {
//        if (!multipartFile.isEmpty()) room.setRoomImage(multipartFile.getBytes());//传了改的头像过来
//        int i = roomService.updateRoom(room);
//        if (i > 0) return Result.success();
//        return Result.error("");
//    }
    @PutMapping
    public Result updateRoom(@RequestBody Room room) throws IOException {
        int i = roomService.updateRoom(room);
        if (i > 0) return Result.success();
        return Result.error("");
    }


}
