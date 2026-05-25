package com.example.it211ss7b3.aspect;

import com.example.it211ss7b3.annotation.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OTPAspect {

    // giả lập OTP đúng
    private static final String VALID_OTP = "123456";

    @Around("@annotation(requiresOTP) && args(.., otp)")
    public Object checkOTP(ProceedingJoinPoint joinPoint,
                           RequiresOTP requiresOTP,
                           String otp) throws Throwable {

        // chặn OTP rỗng / null
        if (otp == null || otp.isBlank()) {
            return "Lỗi: OTP không được để trống";
        }

        // verify OTP
        if (!VALID_OTP.equals(otp)) {
            return "Lỗi: OTP không hợp lệ";
        }

        return joinPoint.proceed();
    }
}