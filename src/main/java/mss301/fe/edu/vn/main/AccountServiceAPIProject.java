package mss301.fe.edu.vn.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan({ "mss301.fe.edu.vn.controllers","mss301.fe.edu.vn.services","mss301.fe.edu.vn.configs" })
@EnableJpaRepositories(basePackages = "mss301.fe.edu.vn.repositories")
@EntityScan(basePackages = "mss301.fe.edu.vn.pojos")
public class AccountServiceAPIProject {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceAPIProject.class, args);
    }

}
