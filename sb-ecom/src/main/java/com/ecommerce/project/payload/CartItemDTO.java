package com.ecommerce.project.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDTO {

    private  Long  CartItemID;
    private CartDto cartDto;
    private  ProductDTO productDTO;
     private  Integer Qunitity;

     private  Double discount;
     private Double productPrice;
}
