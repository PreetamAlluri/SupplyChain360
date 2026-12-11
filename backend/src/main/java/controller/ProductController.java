
package com.preetam.supplychain360.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class ProductController {

    @GetMapping("/api/products")
    public String getProducts() {
        return "MacBook Pro";
    }
}

