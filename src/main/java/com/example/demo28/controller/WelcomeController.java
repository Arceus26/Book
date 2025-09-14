package com.example.demo28.controller;

import com.example.demo28.model.Item;
import com.example.demo28.model.User;
import com.example.demo28.service.ItemService;
import com.example.demo28.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
public class WelcomeController {

    @Autowired
    private ItemService itemService;

    @Autowired
    private UserService userService;

//    private static final String UPLOAD_DIR = "src/main/resources/static/uploads/";
    private static final String UPLOAD_DIR = "uploads/";

    @PostMapping("/add-item")
    public String addItem(@RequestParam String name,
                          @RequestParam String description,
                          @RequestParam(required = false) MultipartFile image) throws IOException {

        // Luăm utilizatorul logat
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.findByUsername(username);

        Item item = new Item();
        item.setName(name);
        item.setDescription(description);
        item.setUser(user);

        // Salvăm imaginea dacă există
        if (image != null && !image.isEmpty()) {
            // Creăm directorul dacă nu există
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR, fileName);
            Files.write(filePath, image.getBytes());

            // în DB salvăm doar path-ul web
            item.setImageUrl("/uploads/" + fileName);
        }
        itemService.addItem(item);
        return "redirect:/welcome";
    }

    @PostMapping("/delete-item/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemService.deleteById(id);
        return "redirect:/welcome";
    }

    @PostMapping("/update-item/{id}")
    public String updateItem(@PathVariable Long id,
                             @RequestParam String name,
                             @RequestParam String description,
                             @RequestParam(required = false) MultipartFile image) throws IOException {

        Item item = itemService.findById(id);
        if (item != null) {
            item.setName(name);
            item.setDescription(description);

            // actualizare imagine dacă se trimite una nouă
            if (image != null && !image.isEmpty()) {
                File uploadDir = new File("src/main/resources/static/uploads/");
                if (!uploadDir.exists()) uploadDir.mkdirs();

                String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();
                Path filePath = Paths.get(UPLOAD_DIR, fileName);
                Files.write(filePath, image.getBytes());
                item.setImageUrl("/uploads/" + fileName);
            }

            itemService.addItem(item); // saveAndFlush
        }
        return "redirect:/welcome";
    }



    @GetMapping("/welcome")
    public String showWelcomePage(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.findByUsername(username);

        // luam fresh din DB
        model.addAttribute("items", itemService.findAllByUser(user));
        return "welcome";
    }

}
