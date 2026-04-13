package com.example.session07.bai4;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Controller("foodControllerBai4")
@RequestMapping("/food")
public class FoodController {

    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @GetMapping("/upload")
    public String showUploadForm() {
        return "upload-form";
    }

    @PostMapping("/submit")
    public String submitForm(@RequestParam("name") String name,
                             @RequestParam("file") MultipartFile file,
                             RedirectAttributes redirectAttributes) throws IOException {

        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "File rỗng!");
            return "redirect:/food/upload";
        }

        // Sinh tên file duy nhất
        String uniqueFileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        File dest = new File(UPLOAD_DIR + uniqueFileName);
        file.transferTo(dest);

        Food food = new Food(name, dest.getAbsolutePath());

        redirectAttributes.addFlashAttribute("message", "Upload thành công!");
        redirectAttributes.addFlashAttribute("food", food);

        return "redirect:/food/detail";
    }

    @GetMapping("/detail")
    public String foodDetail(Model model) {
        return "food-detail";
    }
}