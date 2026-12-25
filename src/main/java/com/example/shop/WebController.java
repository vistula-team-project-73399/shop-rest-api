package com.example.shop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Controller
public class WebController {

    private final ProductRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${partner.api.url}")
    private String partnerApiUrl;

    public WebController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String home(Model model) {
        // 1. Наши товары из нашей БД
        model.addAttribute("ourProducts", repository.findAll());

        // 2. Товары напарника через REST API
        try {
            Product[] external = restTemplate.getForObject(partnerApiUrl, Product[].class);
            List<Product> externalProducts = external != null ? Arrays.asList(external) : List.of();
            model.addAttribute("externalProducts", externalProducts);
            model.addAttribute("partnerError", false);
        } catch (Exception e) {
            model.addAttribute("externalProducts", List.of());
            model.addAttribute("partnerError", true);
        }

        return "index";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product) {
        repository.save(product);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}