package com.ecommerce.project.controller;


import com.ecommerce.project.payload.CartDto;
import com.ecommerce.project.service.Cartservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CartController {

    @Autowired
    private Cartservice cartservice;
    @PostMapping("/cart/product/{productId}/quantity/{quantity}")
    public ResponseEntity<CartDto> addproducttocart(@PathVariable Long productId,@PathVariable Integer quantity){
         CartDto cartDto= cartservice.addProductToCart(productId,quantity);
         return  new ResponseEntity<CartDto>(cartDto, HttpStatus.CREATED);
    }


}
