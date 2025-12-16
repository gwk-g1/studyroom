package cn.itcast.demo.project144.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seat {
    private Integer id;
    private Integer roomId;
    private String position;//eg(2,9)
    private Integer status;//0暂时不开放使用,1正常使用

}
