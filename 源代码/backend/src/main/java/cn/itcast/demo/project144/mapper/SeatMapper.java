package cn.itcast.demo.project144.mapper;

import cn.itcast.demo.project144.pojo.Room;
import cn.itcast.demo.project144.pojo.Seat;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SeatMapper {
    @Select("select * from seat where room_id=#{roomId}")
    List<Seat> findSeatListByRoomId(Integer roomId);
    @Insert("insert into seat values(null,#{roomId},#{status},#{position})")
    int addSeat(Seat seat);

    int updateSeat(Seat seat);
    @Delete("delete from seat where id=#{id}")
    int delSeat(Integer id);

}
