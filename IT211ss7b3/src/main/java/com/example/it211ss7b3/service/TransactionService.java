package com.example.it211ss7b3.service;

import com.example.it211ss7b3.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công: " + amount;
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công tới " + toUser;
    }

    // KHÔNG cần OTP
    public String getBalance() {
        return "Số dư hiện tại: 10,000,000 VND";
    }
}