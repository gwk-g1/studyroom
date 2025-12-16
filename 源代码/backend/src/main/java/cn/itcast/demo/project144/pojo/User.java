package cn.itcast.demo.project144.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer id;
    private String username;//用户名（真实姓名）
    private String password;
    private String role;//student|administrator
    private String className;


}
