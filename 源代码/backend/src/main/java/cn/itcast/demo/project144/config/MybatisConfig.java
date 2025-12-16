package cn.itcast.demo.project144.config;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
@MapperScan("cn.itcast.demo.project144.mapper")
public class MybatisConfig {

    @Bean
    public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
        SqlSessionFactoryBean sessionFactory = new SqlSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);
        // 其他配置...
        // 1. 配置 MyBatis 驼峰命名转换（解决之前你问的 map-underscore-to-camel-case 失效问题）
        org.apache.ibatis.session.Configuration config = new org.apache.ibatis.session.Configuration();
        config.setMapUnderscoreToCamelCase(true); // 开启下划线转驼峰
        sessionFactory.setConfiguration(config);

       /* // 2. 配置 MyBatis 映射文件路径（如果 Mapper 是 XML 形式）
        sessionFactory.setMapperLocations(new PathMatchingResourcePatternResolver()
                .getResources("classpath:mapper/*.xml"));

        // 3. 配置实体类别名包（简化 XML 中的类型引用）
        sessionFactory.setTypeAliasesPackage("cn.itcast.demo.project144.pojo");
        */
        return sessionFactory.getObject();
    }
//    @Bean
//    public MapperScannerConfigurer getMapperScannerConfigurer(){
//        MapperScannerConfigurer mapperScannerConfigurer = new MapperScannerConfigurer();
//        mapperScannerConfigurer.setBasePackage("cn.jx.jjvu.news.dao");
//        return mapperScannerConfigurer;
//    }
}