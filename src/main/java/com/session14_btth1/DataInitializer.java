package com.session14_btth1;

import com.session14_btth1.service.BankingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(BankingService bankingService) {
        return args -> {
            if (bankingService.getAllAccounts().isEmpty()) {
                bankingService.createAccount("Nguyen Van A", 1000.0);
                bankingService.createAccount("Tran Thi B", 2000.0);
                bankingService.createAccount("Le Van C", 500.0);
                System.out.println("Initial accounts created.");
            }
        };
    }
}
