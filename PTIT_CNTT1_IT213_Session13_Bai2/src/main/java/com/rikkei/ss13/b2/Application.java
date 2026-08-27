package com.rikkei.ss13.b2;

import com.rikkei.ss13.b2.service.LogisticsPromptService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final LogisticsPromptService promptService;

    public Application(LogisticsPromptService promptService) {
        this.promptService = promptService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("   LOGISTICS PROMPT ENGINEERING - BÀI 2 (SS13)");
        System.out.println("=================================================");

        String prompt = promptService.buildLogisticsPrompt("RKX-20260825-9988", "Tra cứu lộ trình đơn hàng");
        System.out.println(prompt);
        System.out.println("=================================================");
    }
}
