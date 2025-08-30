package com.ajith.e_commerce.controller;

import com.ajith.e_commerce.model.Products;
import com.ajith.e_commerce.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

private  final ProductService productService;
    @GetMapping("/create")
    public String showCreateProduct(Model model){
        model.addAttribute("product", new Products());
        return "create-product";
    }
    @PostMapping("/create")
    public String createProduct(@Valid @ModelAttribute("product") Products product, BindingResult result, Model model) {
        if (result.hasErrors()){
            return "create-product";
        }
        productService.createProduct(product);
        return "redirect:/home";
    }
    @GetMapping("/update")
    public String showUpdateProduct(@RequestParam("id") UUID id , Model model){
        Products product = productService.getProductById(id);
        model.addAttribute("product",product);
        return "update-product";
    }
    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable("id") UUID id ,@Valid @ModelAttribute("product") Products products, BindingResult result, Model model) {
        Products product = productService.getProductById(id);
        BeanUtils.copyProperties(products,product);
        productService.createProduct(product);
        return "redirect:/home";

    }
    @GetMapping("/{id}")
    public String getProductByID(@PathVariable("id") UUID id, Model model){
        Products product = productService.getProductById(id);
        model.addAttribute("product",product);
        return "view-product";
    }
    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") UUID id){
        productService.deleteById(id);
        return "redirecr:/home";
    }

}
