package com.example.session07.bai3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    // Bộ nhớ tạm
    private static final List<Food> foods = new ArrayList<>();

    @GetMapping("/add")
    public String showAddForm(Model model) {
        List<String> categories = List.of("Khai vị", "Món chính", "Đồ uống", "Tráng miệng", "Topping");
        model.addAttribute("categories", categories);
        return "food-add"; // view form thêm món
    }

    @PostMapping("/add")
    public String addFood(@RequestParam("name") String name,
                          @RequestParam("category") String category,
                          @RequestParam("price") double price,
                          @RequestParam("image") MultipartFile file,
                          Model model) {

        // Kiểm tra file rỗng
        if (file.isEmpty()) {
            model.addAttribute("error", "Bạn phải đính kèm ảnh!");
            return "food-add";
        }

        // Kiểm tra định dạng file
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null ||
                !(originalFilename.endsWith(".jpg") || originalFilename.endsWith(".png") || originalFilename.endsWith(".jpeg"))) {
            model.addAttribute("error", "Chỉ chấp nhận file ảnh (.jpg, .png, .jpeg)!");
            return "food-add";
        }

        // Kiểm tra giá tiền
        if (price < 0) {
            model.addAttribute("error", "Giá tiền phải >= 0!");
            return "food-add";
        }

        // Lưu file vào thư mục C:/RikkeiFood_Temp/
        String uploadDir = "C:/RikkeiFood_Temp/";
        File dest = new File(uploadDir + originalFilename);
        try {
            file.transferTo(dest);
        } catch (IOException e) {
            model.addAttribute("error", "Lỗi khi lưu file!");
            return "food-add";
        }

        // Tạo Food và thêm vào List
        Food food = new Food(name, category, price, dest.getAbsolutePath());
        foods.add(food);

        // In ra console
        System.out.println("Đã thêm món: " + food.getName() + " - " + food.getCategory()
                + " - " + food.getPrice() + " VNĐ - " + food.getImagePath());
        System.out.println("Tổng số món hiện tại: " + foods.size());

        model.addAttribute("message", "Thêm món thành công!");
        return "food-add";
    }
}