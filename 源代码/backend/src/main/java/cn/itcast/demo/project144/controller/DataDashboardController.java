package cn.itcast.demo.project144.controller;

import cn.itcast.demo.project144.pojo.Record;
import cn.itcast.demo.project144.pojo.Result;
import cn.itcast.demo.project144.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/dashboard")//数据大屏的接口
public class DataDashboardController {
    @Autowired
    private RecordService recordService;
    @GetMapping
    public Result findRecords(){
        List<Record> records = recordService.findRecords();
        return Result.success(records);
    }
    @GetMapping("/{id}")
    public Result findRecordsByUserId(@PathVariable Integer id) {
        List<Record> records = recordService.findRecordsByUserId(id);
        return Result.success(records);

    }

}