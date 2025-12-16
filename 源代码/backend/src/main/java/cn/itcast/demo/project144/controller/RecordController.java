package cn.itcast.demo.project144.controller;


import cn.itcast.demo.project144.pojo.PageBean;
import cn.itcast.demo.project144.pojo.Result;
import cn.itcast.demo.project144.pojo.Record;
import cn.itcast.demo.project144.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/record")
public class RecordController {
    @Autowired
    private RecordService recordService;

    @PostMapping
    public Result addRecord(@RequestBody Record record) {
        int i = recordService.addRecord(record);
        if (i > 0) return Result.success();
        return Result.error("");
    }

    @PutMapping
    public Result updateRecord(@RequestBody Record record) {
        int i = recordService.updateRecord(record);
        if (i > 0) return Result.success();
        return Result.error("");
    }

    @GetMapping("/{id}")
    public Result findRecordsByUserId(@PathVariable Integer id) {
        List<Record> records = recordService.findRecordsByUserId(id);
        return Result.success(records);

    }

    @GetMapping//get请求和
    public Result findAllRecords(@RequestParam(defaultValue = "1") Integer page,
                                 @RequestParam(required = false) Integer userId,
                                 @RequestParam(required = false) Integer status,
                                 @RequestParam(required = false) String username,
                                 @RequestParam(required = false) String className,
                                 @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate reserveDate,
                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        System.out.print(userId + ",");
        System.out.print(status + ",");
        System.out.print(username + ",");
        System.out.print(className + ",");
        System.out.print(reserveDate + ",");
        System.out.print(page + ",");
        System.out.print(pageSize + ",");
//        PageBean pageBean= recordService.findAllRecords(page,pageSize);
        PageBean pageBean = recordService.findAllRecords(page, pageSize, userId, status, username, className, reserveDate);
        System.out.println(pageBean);
        return Result.success(pageBean);
    }

    /*@GetMapping("/SearchByUsername/{username}")
    public Result SearchByUsername(@PathVariable String username,@RequestParam(defaultValue = "1") Integer page,
                                 @RequestParam(defaultValue = "10") Integer pageSize){
        PageBean pageBean= recordService.findAllRecords(page,pageSize);
        return Result.success(pageBean);
    }
    @GetMapping("/SearchByClassName/{className}")
    public Result SearchByClassName(@PathVariable String className,@RequestParam(defaultValue = "1") Integer page,
                                   @RequestParam(defaultValue = "10") Integer pageSize){
        PageBean pageBean= recordService.findAllRecords(page,pageSize);
        return Result.success(pageBean);
    }
    @GetMapping("/SearchByUserId/{userId}")
    public Result SearchByUserId(@PathVariable Integer userId,@RequestParam(defaultValue = "1") Integer page,
                                   @RequestParam(defaultValue = "10") Integer pageSize){
        PageBean pageBean= recordService.findAllRecords(page,pageSize);
        return Result.success(pageBean);
    }
    @GetMapping("/SearchByStatus/{status}")
    public Result SearchByStatus(@PathVariable Integer status,@RequestParam(defaultValue = "1") Integer page,
                                 @RequestParam(defaultValue = "10") Integer pageSize){
        PageBean pageBean= recordService.findAllRecords(page,pageSize);
        return Result.success(pageBean);
    }
    @GetMapping("/SearchByReserveDate/{reserveDate}")
    public Result SearchByReserveDate(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date reserveDate, @RequestParam(defaultValue = "1") Integer page,
                                      @RequestParam(defaultValue = "10") Integer pageSize){
        System.out.println(reserveDate);
        System.out.println(page);
        System.out.println(pageSize);
        PageBean pageBean= recordService.findAllRecords(page,pageSize);
        return Result.success(pageBean);
    }*/


}
