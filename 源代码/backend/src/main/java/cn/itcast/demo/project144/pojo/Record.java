package cn.itcast.demo.project144.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Record {
    private Integer id;
    private Integer userId;//申请人id
    private String username;
    private String className;//班级
    private Integer roomId;
    private Integer seatId;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate reserveDate;//
    private Integer status;//0申请中,1申请成功,2申请失败,3已取消
    private Integer operatorId;//操作者id
    private LocalDateTime time;//申请发起的日期时间

}
