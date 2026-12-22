package com.pharmacy.pharmacyservice.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BranchInfoStartupRunner implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(BranchInfoStartupRunner.class);

    @Value("${app.branch-name:Nha Thuoc Mac Dinh}")
    private String branchName;

    @Value("${app.hotline:19000000}")
    private String hotline;

    @Override
    public void run(String... args) {
        System.out.println("===========================================");
        System.out.println("Khoi dong thanh cong chi nhanh: " + branchName);
        System.out.println("Hotline ho tro: " + hotline);
        System.out.println("===========================================");
        logger.info("Pharmacy started -> branchName='{}', hotline='{}'", branchName, hotline);
    }
}
