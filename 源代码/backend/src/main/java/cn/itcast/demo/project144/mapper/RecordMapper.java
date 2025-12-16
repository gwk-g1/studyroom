package cn.itcast.demo.project144.mapper;

import cn.itcast.demo.project144.pojo.Record;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface RecordMapper {

    @Insert("insert into record values(null,#{userId},#{username},#{className},#{roomId},#{seatId},#{reserveDate},0,null,now())")
    int addRecord(Record record);
//    @Delete("delete from record where id=#{id}")
//    int delRecord(Integer id);
//    @Update("update record set status=#{status},operator_id=#{operatorId} where id=#{id}")
    int updateRecord(Record record);
//    @Select("select * from record where id=#{id}")
//    Record findRecordById(Integer id);
//    @Select("select * from record where status in (0,1,2)")
//    List<Record> findAllRecords();
//    @Select("select * from record where ...")
    List<Record> findAllRecords(Integer userId, Integer status, String username, String className, LocalDate reserveDate);
    @Select("select * from record where user_id=#{userId}")
    List<Record> findRecordsByUserId(Integer userId);
    @Select("select * from record where seat_id=#{seatId}")
    List<Record> findRecordsBySeatId(Integer seatId);
    @Select("select * from record")
    List<Record> findRecords();
}
