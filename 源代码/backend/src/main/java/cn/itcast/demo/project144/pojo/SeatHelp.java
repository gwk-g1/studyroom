package cn.itcast.demo.project144.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
//Seat的升级类
public class SeatHelp {
    private Integer id;
    private Integer roomId;
    private String position;
    private Integer status;
    List<Record> reservationList;//申请列表

}

