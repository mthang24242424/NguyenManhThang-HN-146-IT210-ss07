package com.example.session07.bai5;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalState(IllegalStateException ex, Model model) {
        if (ex.getMessage() != null && ex.getMessage().contains("exceeds maximum size")) {
            model.addAttribute("errorMessage", "File quá lớn (vượt quá 10MB)!");
            return "error";
        }
        model.addAttribute("errorMessage", "Lỗi hệ thống: " + ex.getMessage());
        return "error";
    }
}