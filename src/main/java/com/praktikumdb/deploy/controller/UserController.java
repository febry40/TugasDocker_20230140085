package com.praktikumdb.deploy.controller;

import com.praktikumdb.deploy.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@Controller
public class UserController {

    // Lokasi folder foto kamu
    private final String UPLOAD_DIR = "src/main/resources/static/images/";

    @GetMapping("/")
    public String root() {
        return "redirect:/home";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        if(username.equals("admin") && password.equals("20230140083")) {
            return "redirect:/home";
        }
        return "login";
    }

    @GetMapping("/home")
    public String home(Model model) {
        // Kita buat objek kosong agar halaman home tidak error saat pertama dibuka
        model.addAttribute("user", new User());
        return "home";
    }

    @PostMapping("/submit")
    public String submit(@RequestParam String nama,
                         @RequestParam String nim,
                         @RequestParam String jk,
                         @RequestParam("fotoFile") MultipartFile file,
                         @RequestParam String kataKata,
                         Model model) {

        try {
            // 1. Proses Simpan Foto ke Folder static.css
            String fileName = file.getOriginalFilename();
            if (fileName != null && !fileName.isEmpty()) {
                Path path = Paths.get(UPLOAD_DIR + fileName);
                Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                model.addAttribute("foto", fileName);
            }

            // 2. Lempar data ke halaman result
            model.addAttribute("nama", nama);
            model.addAttribute("nim", nim);
            model.addAttribute("jk", jk);
            model.addAttribute("kataKata", kataKata);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return "result";
    }
}