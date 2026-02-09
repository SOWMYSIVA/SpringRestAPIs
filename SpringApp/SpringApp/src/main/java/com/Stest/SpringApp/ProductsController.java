package com.Stest.SpringApp;

import com.Stest.SpringApp.Products.Electronics;
import com.Stest.SpringApp.Products.MyClothes;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductsController {
    @GetMapping("/greeting")
    public String greeting(){
        return "Welcome!!";
    }
    @GetMapping("/Clothes")
    public List<MyClothes> ViewClothes(){
        return Arrays.asList(new MyClothes(123,"Shirts","zara",5000),
                new MyClothes(134,"Handbags","Ajio",2500),
                new MyClothes(345,"salwars","Avasa",4500));
    }
    @GetMapping("/Electronics")
    public List<Electronics> ViewElectronicItems(){
        return Arrays.asList(new Electronics(211,"Tv","Samsung",35000,1),
                new Electronics(213,"Mobiles","Vivo",20000,1),
                new Electronics(214,"Speakers","Sony",15000,2));
    }
}
