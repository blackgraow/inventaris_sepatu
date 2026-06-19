package com.inventarissepatu.controller;

import com.inventarissepatu.entity.StockIn;
import com.inventarissepatu.service.ProductService;
import com.inventarissepatu.service.StockInService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/stock-in")
@RequiredArgsConstructor
public class StockInController {

    private final StockInService stockInService;
    private final ProductService productService;

    @GetMapping
    public String list(Pageable pageable, Model model) {
        model.addAttribute("stockIns", stockInService.findAll(pageable));
        return "stock-in/index";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("stockIn", new StockIn());
        model.addAttribute("products", productService.findAll(Pageable.unpaged()));
        return "stock-in/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute StockIn stockIn,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("products", productService.findAll(Pageable.unpaged()));
            return "stock-in/form";
        }

        stockInService.save(stockIn);
        return "redirect:/stock-in";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        stockInService.deleteById(id);
        return "redirect:/stock-in";
    }
}
