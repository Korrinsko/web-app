package com.am.webapp.controller;

import com.am.webapp.entity.Potion;
import com.am.webapp.service.PotionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/potions")
public class PotionController {

    @Autowired
    private PotionService potionService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("potions", potionService.findAll());
        return "potion-list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("potion", new Potion());
        model.addAttribute("pageTitle", "Add Potion");
        return "potion-form";
    }

    @PostMapping("/add")
    public String add(Potion potion) {
        potionService.insert(potion);
        return "redirect:/potions";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("potion", potionService.findById(id));
        model.addAttribute("pageTitle", "Edit Potion");
        return "potion-form";
    }

    @PostMapping("/edit")
    public String edit(Potion potion) {
        potionService.update(potion);
        return "redirect:/potions";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        potionService.deleteById(id);
        return "redirect:/potions";
    }
}