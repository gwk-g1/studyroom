package cn.itcast.demo.project144.service;

import cn.itcast.demo.project144.pojo.PageBean;
import cn.itcast.demo.project144.pojo.Record;
import cn.itcast.demo.project144.pojo.User;

import java.time.LocalDate;
import java.util.List;

//controller对管理员、学生分层了，service不需要分层了，全部方法都在这里
public interface RecordService {
    //公共接口：
    //数据大屏
    List<Record> findRecords();

    //修改预约的状态
    int updateRecord(Record record);
    List<Record> findRecordsBySeatId(Integer seatId);

    //管理员接口：
    //0~2的状态信息都可以拿到
//    PageBean findAllRecords(Integer page, Integer pageSize);
    //筛选，动态sql
    PageBean findAllRecords(Integer page, Integer pageSize, Integer userId, Integer status, String username, String className, LocalDate reserveDate);

    //学生接口：

    //添加预约
    int addRecord(Record record);
    //查询个人的所有预约，0~3的状态信息都可以拿到
    List<Record> findRecordsByUserId(Integer userId);



    //数据库专用接口：数据库自动删除7天前的所有记录，预约一般最多只能给4天
    //待定的接口：
//    Record findRecordById(Integer id);

}
