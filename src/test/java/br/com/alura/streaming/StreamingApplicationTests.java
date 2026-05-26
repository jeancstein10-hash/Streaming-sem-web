package br.com.alura.streaming;

import org.junit.jupiter.api.Test;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StreamingApplicationTests implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(StreamingApplicationTests.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Projeto String sem web numero 1");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }
}
