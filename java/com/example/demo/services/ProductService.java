package com.example.demo.services;
import com.example.demo.Repository.ProductRepo;
import com.example.demo.module.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service  

public class ProductService {
  @Autowired
  ProductRepo repo;
    List<Product> p = new ArrayList<>(Arrays.asList(new Product(101, "Iphone" , 50000), 
    new Product(102, "RealMe", 41520), 
    new Product(103, "Samsung", 587412)));
    public List<Product> getPp(){

        return p;
    }
    public Product getPI(int pi){
        return p.stream()
        .filter(pp -> pp.getPi() == pi)
        .findFirst().orElse(new Product(105, "no item", 0));
     }
     public void addP(Product pr){
        p.add(pr);
  }
  public void up(Product pr){
    int index=0;
    for(int i=0;i<p.size();i++){
        if(p.get(i).getPi() == pr.getPi())
        index=i;
    p.set(index,pr);
    
  }
  /*public void delp(int pi){
    p.remove()

  }*/
}
}
