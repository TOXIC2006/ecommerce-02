package com.ecommerce.project.repositories;

import com.ecommerce.project.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CartItemRepo extends JpaRepository<CartItem,Long>
{

    @Query ("SELECT ci FROM CartItem ci WHERE ci.cart.id =?1 AND ci.product.id=?2")
    CartItemRepo findCarItemByProductIdAndCartId(Long cartId, List<CartItem> products);
}
