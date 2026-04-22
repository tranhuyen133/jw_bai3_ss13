package re.bai3_ss13.config;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
public class HibernateConfig {

    /*
     * PHẦN 1 - PHÂN TÍCH
     *
     * hibernate.dialect cho Hibernate biết đang dùng loại Database nào,
     * ví dụ MySQL, PostgreSQL, Oracle,...
     *
     * Mỗi Database có cú pháp SQL khác nhau. Nếu không khai báo dialect,
     * Hibernate không biết phải sinh câu lệnh SQL theo chuẩn nào,
     * nên có thể báo lỗi:
     * "Hibernate Dialect must be explicitly set"
     *
     * hibernate.hbm2ddl.auto là thuộc tính giúp Hibernate tự động tạo
     * hoặc cập nhật bảng từ các class Entity Java.
     *
     * Ví dụ:
     * hibernate.hbm2ddl.auto = update
     *
     * Khi đó Hibernate có thể tự tạo các bảng như:
     * medicines, prescriptions, prescription_details
     * dựa trên các Entity Medicine, Prescription, PrescriptionDetail.
     */

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();

        // Cấu hình MySQL
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/pharmacy_db?useSSL=false&serverTimezone=UTC");
        dataSource.setUsername("root");
        dataSource.setPassword("123456");

        return dataSource;
    }

    @Bean
    public LocalSessionFactoryBean sessionFactory() {
        LocalSessionFactoryBean factoryBean = new LocalSessionFactoryBean();

        factoryBean.setDataSource(dataSource());

        // Package chứa các Entity
        factoryBean.setPackagesToScan("com.pharmacy.model.entity");

        factoryBean.setHibernateProperties(hibernateProperties());

        return factoryBean;
    }

    private Properties hibernateProperties() {
        Properties properties = new Properties();

        // Bắt buộc: khai báo Hibernate đang dùng MySQL
        properties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

        // Tự động tạo/cập nhật bảng từ Entity
        properties.put("hibernate.hbm2ddl.auto", "update");

        // Hiển thị SQL trên console
        properties.put("hibernate.show_sql", "true");

        // Format SQL cho dễ đọc
        properties.put("hibernate.format_sql", "true");

        return properties;
    }

    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory) {
        HibernateTransactionManager transactionManager = new HibernateTransactionManager();

        transactionManager.setSessionFactory(sessionFactory);

        return transactionManager;
    }
}
