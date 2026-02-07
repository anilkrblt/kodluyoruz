package com.anilk.kodluyoruz.transaction;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import javax.sql.DataSource;

@Configuration
public class BookstoreConfiguration {

    @Bean
    public DriverManagerDataSource dataSource() {
        var dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.postgresql.Driver");
        dataSource.setUrl("jdbc:postgresql://localhost:5432/bookstore");
        dataSource.setUsername("postgres");
        dataSource.setPassword("password");
        return dataSource;
    }

    @Bean
    public JdbcBookShop jdbcBookShop(DataSource dataSource) {
        return new JdbcBookShop(dataSource);
    }
// Yalnızca tek bir veri kaynağıyla uğraştığınız ve ona JDBC ile eriştiğiniz için DataSourceTransactionManager seçilmeli
    @Bean
    public DataSourceTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean
    public TransactionalJdbcBookShop bookShop(DataSource dataSource, PlatformTransactionManager transactionManager) {
        return new TransactionalJdbcBookShop(transactionManager, dataSource);
    }

    @Bean
    public R2dbcTransactionManager transactionManager(ConnectionFactory cf) {
        return new R2dbcTransactionManager(cf);
    }

    @Bean
    public TransactionalR2dbcBookShop bookShop(ReactiveTransactionManager txManager, ConnectionFactory cf) {
        return new TransactionalR2dbcBookShop(txManager, cf);
    }

    @Bean
    public TransactionTemplate transactionTemplate(PlatformTransactionManager ptm) {
        return new TransactionTemplate(ptm);
    }

    @Bean
    public TransactionTemplateJdbcBookShop bookShop(DataSource ds, TransactionTemplate tt) {
        return new TransactionTemplateJdbcBookShop(tt, ds);
    }
}
