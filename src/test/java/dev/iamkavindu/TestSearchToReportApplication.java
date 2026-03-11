package dev.iamkavindu;

import org.springframework.boot.SpringApplication;

public class TestSearchToReportApplication {

    public static void main(String[] args) {
        SpringApplication.from(Application::main).with(TestcontainersConfiguration.class).run(args);
    }

}
