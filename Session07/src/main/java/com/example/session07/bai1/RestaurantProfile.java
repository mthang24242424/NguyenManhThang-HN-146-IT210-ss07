package com.example.session07.bai1;

import org.springframework.web.bind.annotation.PostMapping;

public class RestaurantProfile {
    private String name;
    private String phone;
    private boolean active;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @PostMapping("/merchant/update-profile")
    public String updateProfile( RestaurantProfile profile) {
        System.out.println("Tên quán:" + profile.getName());
        return "success";
    }
}
