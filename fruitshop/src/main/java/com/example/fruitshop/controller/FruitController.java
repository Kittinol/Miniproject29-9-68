package com.example.fruitshop.controller;

import com.example.fruitshop.entity.Fruit;
import com.example.fruitshop.repository.FruitRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class FruitController {
    private final FruitRepository fruitRepository;

    public FruitController(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    @GetMapping("/")
    public String listFruits(Model model) {
        List<Fruit> fruits = fruitRepository.findAll();
        model.addAttribute("fruits", fruits);
        return "index";
    }

    // เพิ่ม method นี้
    @PostMapping("/add")
    public String addFruit(@RequestParam String name,
                           @RequestParam Double price,
                           @RequestParam Integer stock) {
        Fruit fruit = new Fruit(name, price, stock);
        fruitRepository.save(fruit);
        return "redirect:/";  // กลับไปหน้าแรกหลังเพิ่มข้อมูล
    }
}