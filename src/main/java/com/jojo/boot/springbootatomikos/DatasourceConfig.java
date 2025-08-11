package com.jojo.boot.springbootatomikos;

import com.atomikos.spring.AtomikosDataSourceBean;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.util.Properties;

/**
 * 注意： 需要修改postgresql的配置文件postgresql.conf里的max_prepared_transactions为大于0的数字
 */
@Configuration
public class DatasourceConfig {

    @Bean(name = "ds1")
    @Primary
    public DataSource ds1() {
        AtomikosDataSourceBean xa = new AtomikosDataSourceBean();
        xa.setUniqueResourceName("pg1");
        xa.setXaDataSourceClassName("org.postgresql.xa.PGXADataSource");

        Properties props = new Properties();
        props.setProperty("user", "postgres");
        props.setProperty("password", "123456");
        props.setProperty("serverName", "localhost");
        props.setProperty("portNumber", "5432");
        props.setProperty("databaseName", "jta_db1");
//        xa.setMinPoolSize(5);
//        xa.setMaxPoolSize(20);
//        xa.setBorrowConnectionTimeout(60);
//        xa.setMaxIdleTime(60);
//        xa.setMaintenanceInterval(30);

        xa.setXaProperties(props);
        return xa;
    }

    @Bean(name = "ds2")
    public DataSource ds2() {
        AtomikosDataSourceBean xa = new AtomikosDataSourceBean();
        xa.setUniqueResourceName("pg2");
        xa.setXaDataSourceClassName("org.postgresql.xa.PGXADataSource");
//        xa.setMinPoolSize(5);
//        xa.setMaxPoolSize(20);
//        xa.setBorrowConnectionTimeout(60);
//        xa.setMaxIdleTime(60);
//        xa.setMaintenanceInterval(30);
        Properties props = new Properties();
        props.setProperty("user", "postgres");
        props.setProperty("password", "123456");
        props.setProperty("serverName", "localhost");
        props.setProperty("portNumber", "5432");
        props.setProperty("databaseName", "jta_db2");

        xa.setXaProperties(props);
        return xa;
    }

    @Bean
    public JdbcTemplate jdbcTemplate1(@Qualifier("ds1") DataSource ds1) {
        return new JdbcTemplate(ds1);
    }

    @Bean
    public JdbcTemplate jdbcTemplate2(@Qualifier("ds2") DataSource ds2) {
        return new JdbcTemplate(ds2);
    }

}
