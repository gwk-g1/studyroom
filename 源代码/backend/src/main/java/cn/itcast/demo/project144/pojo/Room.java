package cn.itcast.demo.project144.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Room {
    private Integer id;
    private String name;//自习室名称
    private Integer status;//0暂时不开放使用,1正常使用;OPEN|CLOSED
    private String address;//具体地址
    private List<Seat> seatList;
    private byte[] roomImage;//图片，二进制数据（对应MEDIUMBLOB）
    private String imageBase64;//数据库无该字段，用于图片传输；辅助字段


}
