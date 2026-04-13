package com.example.session07.bai5;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Controller
@RequestMapping("/combo")
public class ComboController {

    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";
    private static final List<Combo> comboList = new ArrayList<>();

    @GetMapping("/form")
    public String showForm() {
        return "combo-form";
    }

    @PostMapping("/submit")
    public String submitCombo(@RequestParam("items") List<String> items,
                              @RequestParam("banner") MultipartFile banner,
                              RedirectAttributes redirectAttributes) throws IOException {

        if (items.size() < 2) {
            redirectAttributes.addFlashAttribute("message", "Combo phải có ít nhất 2 món!");
            return "redirect:/combo/form";
        }

        String uniqueFileName = UUID.randomUUID().toString() + "_" + banner.getOriginalFilename();
        File dest = new File(UPLOAD_DIR + uniqueFileName);
        banner.transferTo(dest);

        Combo combo = new Combo(items, dest.getAbsolutePath());
        comboList.add(combo);

        // In ra console dạng JSON thủ công
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"itemList\":").append(combo.getItemList());
        sb.append(", \"bannerPath\":\"").append(combo.getBannerPath()).append("\"");
        sb.append("}");
        System.out.println(sb.toString());

        redirectAttributes.addFlashAttribute("combo", combo);
        redirectAttributes.addFlashAttribute("message", "Tạo combo thành công!");
        return "redirect:/combo/detail";
    }

    @GetMapping("/detail")
    public String comboDetail(Model model) {
        return "combo-detail";
    }
}