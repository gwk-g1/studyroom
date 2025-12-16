package cn.itcast.demo.project144;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
//@MapperScan("cn.itcast.demo.project144.mapper")  // 扫描整个包下的所有Mapper接口
public class Project144Application {

    public static void main(String[] args) {
        SpringApplication.run(Project144Application.class, args);
    }

}
