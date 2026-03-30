package ru.shortcut;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;


@SpringBootApplication
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = {"ru.shortcut.repository"})
public class EmptyCrud {

    public static void main(String[] args) {
        SpringApplication.run(EmptyCrud.class, args);
    }

}
