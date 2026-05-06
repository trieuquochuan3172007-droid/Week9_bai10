package com.auction;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankSystem {
    // Khởi tạo Logger chuyên nghiệp
    private static final Logger logger = LoggerFactory.getLogger(BankSystem.class);

    public void deposit(double amount) {
        if (amount > 0) {
            // Sử dụng Parameterized Logging với dấu {}
            logger.info("Đang nạp tiền: {} VND", amount);
        } else {
            // Sử dụng ERROR level cho các ngoại lệ
            logger.error("Số tiền nạp không hợp lệ: {}", amount);
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public static void main(String[] args) {
        logger.info("Hệ thống ngân hàng đang khởi động...");
        // Code của Huân ở đây
    }
}