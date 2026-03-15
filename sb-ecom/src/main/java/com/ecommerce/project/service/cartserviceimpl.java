

import com.ecommerce.project.exceptions.APIException;
import com.ecommerce.project.exceptions.ResourceNotFoundException;
import com.ecommerce.project.model.Cart;
import com.ecommerce.project.model.CartItem;
import com.ecommerce.project.model.Product;
import com.ecommerce.project.payload.CartDto;
import com.ecommerce.project.payload.ProductDTO;
import com.ecommerce.project.repositories.CartItemRepo;
import com.ecommerce.project.repositories.CartRepo;
import com.ecommerce.project.repositories.ProductRepository;
import com.ecommerce.project.service.Cartservice;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class cartservice01impl implements Cartservice {

    @Autowired
    CartRepo cartRepo;

    @Autowired
    AuthUtil authUtil;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CartItemRepo cartItemRepo;


    @Autowired
    ModelMapper modelMapper;

    @Override
    // use can use cardto
    public Object addProductToCart(Long productId, Integer quantity) {
        // find the secxisting the cart
        // reterive the profuct  detalis
        //perform validation
       Cart cart = CreateCart();
        Product product = productRepository.findById(productId)
                .orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
         CartItemRepo cartItem=cartItemRepo.findCarItemByProductIdAndCartId(cart.getCartId(),product.getProducts());
         if( cartItem!=null){
             return  new APIException("product"+ product.getProductName()+"alredy exits");

         }
         if(product.getQuantity()<=0){
              return  new APIException(product.getProductName()+" is not available");
         }
        if(product.getQuantity()<quantity){
            return  new APIException("Pelase make an order of  less quantiy for this  product "+product.getProductName());
        }
        CartItem  newcartItem= new CartItem();
        newcartItem.setProduct(product);
       newcartItem.setCart(cart);
       newcartItem.setQuantity(quantity);
       newcartItem.setDiscount(product.getDiscount());
        newcartItem.setProductPrice(product.getSpecialPrice());

        cartItemRepo.save(newcartItem);

       // leaving for the place holder
        product.setQuantity(product.getQuantity()-quantity);
        cart.setTotalprice(cart.getTotalprice()+ product.getSpecialPrice()*quantity);
        cartRepo.save(cart);
        CartDto cartDto = modelMapper.map(cart,CartDto.class);

        List<CartItem> cartItems=  cart.getCartItemList();
        Stream<ProductDTO> productDTOStream = cartItems.stream()
                .map(item -> {
                    ProductDTO map = modelMapper.map(item.getProduct(), ProductDTO.class);
                    map.setQuantity((int) item.getQuantity());
                    return map;
                });
        cartDto.setProductDTOS(productDTOStream.toList());
        return  cartDto;
    }
    private Cart CreateCart() {
        Cart usercart = cartRepo.findCartByEmail(authUtil.loggedInEmail());
         if(usercart!=null ){
             return  usercart;
         }
        Cart cart = new Cart();
         cart.setTotalprice(0.0);
         cart.setUser(authUtil.loggedInUser());
         Cart newcart= cartRepo.save(cart);
         

         return  newcart;
    }
}

public void main() {
}
