package com.inventarissepatu.controller;

import com.inventarissepatu.entity.StockOut;
import com.inventarissepatu.service.ProductService;
import com.inventarissepatu.service.StockOutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/stock-out")
@RequiredArgsConstructor
public class StockOutController {

    private final StockOutService stockOutService;
    private final ProductService productService;

    @GetMapping
    public String list(Pageable pageable, Model model) {
        model.addAttribute("stockOuts", stockOutService.findAll(pageable));
        return "stock-out/index";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("stockOut", new StockOut());
        model.addAttribute("products", productService.findAll(Pageable.unpaged()));
        return "stock-out/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute StockOut stockOut,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("products", productService.findAll(Pageable.unpaged()));
            return "stock-out/form";
        }

        try {
            stockOutService.save(stockOut);
        } catch (IllegalStateException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("products", productService.findAll(Pageable.unpaged()));
            return "stock-out/form";
        }

        return "redirect:/stock-out";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        stockOutService.deleteById(id);
        return "redirect:/stock-out";
    }
}
