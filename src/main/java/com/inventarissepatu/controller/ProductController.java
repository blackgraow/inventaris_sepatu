package com.inventarissepatu.controller;

import com.inventarissepatu.entity.Product;
import com.inventarissepatu.service.CategoryService;
import com.inventarissepatu.service.ProductService;
import com.inventarissepatu.service.SupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final SupplierService supplierService;

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) Long categoryId,
                       @RequestParam(required = false) Long supplierId,
                       @RequestParam(required = false) String merk,
                       @RequestParam(required = false) Integer lowStock,
                       @RequestParam(defaultValue = "namaSepatu") String sort,
                       @RequestParam(defaultValue = "asc") String dir,
                       Pageable pageable,
                       Model model) {
        Sort sortSpec = Sort.by(dir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC, sort);
        Pageable pageableWithSort = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sortSpec);

        model.addAttribute("products", productService.filter(keyword, categoryId, supplierId, merk, lowStock, pageableWithSort));
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("supplierId", supplierId);
        model.addAttribute("merk", merk);
        model.addAttribute("lowStock", lowStock);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        model.addAttribute("categories", categoryService.findAll(Pageable.unpaged()));
        model.addAttribute("suppliers", supplierService.findAll(Pageable.unpaged()));
        return "products/index";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.findAll(Pageable.unpaged()));
        model.addAttribute("suppliers", supplierService.findAll(Pageable.unpaged()));
        return "products/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Product product,
                       BindingResult bindingResult,
                       @RequestParam(value = "gambarFile", required = false) MultipartFile gambarFile,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll(Pageable.unpaged()));
            model.addAttribute("suppliers", supplierService.findAll(Pageable.unpaged()));
            return "products/form";
        }

        if (gambarFile != null && !gambarFile.isEmpty()) {
            try {
                String fileName = UUID.randomUUID() + "_" + gambarFile.getOriginalFilename();
                Path uploadDir = Paths.get("src/main/resources/static/images/products");
                Files.createDirectories(uploadDir);
                Files.copy(gambarFile.getInputStream(), uploadDir.resolve(fileName));
                product.setGambar("/images/products/" + fileName);
            } catch (IOException e) {
                throw new IllegalStateException("Gagal mengunggah gambar produk", e);
            }
        }

        productService.save(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findById(id));
        model.addAttribute("categories", categoryService.findAll(Pageable.unpaged()));
        model.addAttribute("suppliers", supplierService.findAll(Pageable.unpaged()));
        return "products/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        productService.deleteById(id);
        return "redirect:/products";
    }
}
