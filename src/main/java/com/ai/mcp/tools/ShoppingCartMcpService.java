package com.ai.mcp.tools;

import com.ai.mcp.entity.CartItem;
import com.ai.mcp.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ShoppingCartMcpService {
    private final CartItemRepository cartItemRepository;

//    public ShoppingCartMcpService(CartItemRepository cartItemRepository) {
//        this.cartItemRepository = cartItemRepository;
//    }
    // till 23:50 , I have watched the video so from there start the video so that it will
    // be continued.

    // Tools
    private static final Map<String , Double> PRODUCTS = Map.of(
            "iphone" , 79999.0,
            "Macbook Air",129999.0,
            "Boat Airpods", 1999.0
    ); // product details as a data

    @Tool(name="addToCart",
            description = "add a product to the shopping cart and if product " +
                    "already exists then update the quantity")
    public String addToCart(@ToolParam String productName , @ToolParam int quantity){
        if(!PRODUCTS.containsKey(productName)){
            return "product not found";
        }
        Double price = PRODUCTS.get(productName);

        CartItem cartItem = cartItemRepository.findByProductId(productName);
        if(cartItem == null){
            cartItem = new CartItem();
            cartItem.setProductId(productName);
            cartItem.setProductName(productName);
            cartItem.setQuantity(quantity);
        }else{
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        }
        cartItem.setPrice(cartItem.getQuantity() * price);
        cartItemRepository.save(cartItem);
        return quantity + " " + productName +"added to cart. Total price"+cartItem.getPrice();
    }

    // remove tool implementation
    @Tool(name = "removeCart" , description = "remove a product from the shopping cart")
    public String removeCart(@ToolParam String productName){
        cartItemRepository.deleteByProductId(productName);
        return productName + " removed from cart.";
    }

    @Tool(name = "getCart" , description = "fetch a product from the shopping cart")
    public String getCart(@ToolParam String productName){
        CartItem cartItem = cartItemRepository.findByProductId(productName);
        return "your available item in cart is " + cartItem.getProductName();
    }

    @Tool(name = "getCartTotal" , description = "Calculates the total cost of all the items in the shopping cart")
    public double getCartTotal(){
        return cartItemRepository.findAll().stream()
                .mapToDouble(CartItem::getPrice)
                .sum();
    }
}
