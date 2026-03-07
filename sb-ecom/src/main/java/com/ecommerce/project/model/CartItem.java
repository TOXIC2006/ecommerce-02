package com.ecommerce.project.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.websocket.OnMessage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="cartItem")
public class CartItem {

    @Id
    @GeneratedValue( strategy =  GenerationType.IDENTITY)
    private  Long cartItemID;

     @ManyToOne
     @JoinColumn(name = "Cart_id")
     private   Cart cart;

     @ManyToOne
     @JoinColumn(name="product_id")
     private  Product product;

     private  double discount;

     @NotBlank( message = " it should not be blank")
     @Size(min=1  )
     private double quantity;

    @NotBlank( message = " it should not be blank")
    @Size(min=1 )
     private  double  productPrice;


}
