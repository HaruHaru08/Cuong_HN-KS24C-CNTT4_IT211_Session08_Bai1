package com.example.it211_session08_bai01.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* com.example.it211_session08_bai01.service.*.deleteProduct(..)) && args(id, username, role)")
    public void checkDeletePermission(Long id, String username, String role) {
        if ("STAFF".equals(role)) {
            throw new SecurityException("STAFF không có quyền xóa sản phẩm. Chỉ ADMIN mới được phép.");
        }
    }
}