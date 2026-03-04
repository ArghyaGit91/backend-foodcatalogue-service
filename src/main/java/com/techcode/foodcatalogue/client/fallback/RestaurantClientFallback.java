package com.techcode.foodcatalogue.client.fallback;

import com.techcode.foodcatalogue.client.feignclientinfra.RestaurantClient;
import com.techcode.foodcatalogue.dto.Restaurant;
import org.springframework.stereotype.Component;


@Component
public class RestaurantClientFallback implements RestaurantClient {
    @Override
    public Restaurant getRestaurantById(Integer restaurantId) {
        Restaurant fallback = new Restaurant();
        fallback.setId(0);
        fallback.setRestaurantName("Unavailable Restaurant");
        fallback.setAddress("N/A");
        fallback.setCity("N/A");
        fallback.setDescription("Fallback triggered: Restaurant service unavailable");
        return fallback;
    }
}
