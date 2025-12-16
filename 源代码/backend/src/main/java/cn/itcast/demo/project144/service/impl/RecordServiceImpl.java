package cn.itcast.demo.project144.service.impl;

import cn.itcast.demo.project144.mapper.RecordMapper;
import cn.itcast.demo.project144.pojo.PageBean;
import cn.itcast.demo.project144.pojo.Record;
import cn.itcast.demo.project144.pojo.User;
import cn.itcast.demo.project144.service.RecordService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class RecordServiceImpl implements RecordService {
    @Autowired
    private RecordMapper recordMapper;

    @Override
    public List<Record> findRecords() {
        return recordMapper.findRecords();
    }

    @Override
    public int updateRecord(Record record) {
        return recordMapper.updateRecord(record);
    }

    @Override
    public List<Record> findRecordsBySeatId(Integer seatId) {
        return recordMapper.findRecordsBySeatId(seatId);
    }

//    @Override
//    public PageBean findAllRecords(Integer page, Integer pageSize) {
//        PageHelper.startPage(page,pageSize);
//        List<Record> recordList=recordMapper.findAllRecords();
//        Page<Record> p = (Page<Record>) recordList;
//        PageBean pageBean = new PageBean(p.getTotal(), p.getResult());
//        return pageBean;
//    }

    @Override
    public PageBean findAllRecords(Integer page, Integer pageSize, Integer userId, Integer status, String username, String className, LocalDate reserveDate) {
        PageHelper.startPage(page,pageSize);
        List<Record> recordList=recordMapper.findAllRecords(userId, status, username, className, reserveDate);
        Page<Record> p = (Page<Record>) recordList;
        PageBean pageBean = new PageBean(p.getTotal(), p.getResult());
        return pageBean;
    }

    @Override
    public int addRecord(Record record) {
        return recordMapper.addRecord(record);
    }

    @Override
    public List<Record> findRecordsByUserId(Integer userId) {
        return recordMapper.findRecordsByUserId(userId);
    }
}
