package com.example.demo.controller;
import com.example.demo.services.ProductService;
import com.example.demo.module.Product;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController


public class ProductController {
    @Autowired
  private  ProductService s;
    @GetMapping("/product")
    public List<Product> getPp(){
        return s.getPp();
    }
    @GetMapping("/product/{pi}")
    public Product getPI(@PathVariable int pi){
      return s.getPI(pi);
    }
    @PostMapping("/product")
    public void addP(@RequestBody Product pr){
      System.out.println(pr);
      s.addP(pr);
    }
    @PutMapping("/product")
    public void up(@RequestBody Product pr){

      s.up(pr);
    }

    
}
