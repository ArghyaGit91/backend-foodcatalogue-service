package com.techcode.foodcatalogue.bl;


import com.google.gson.Gson;
//import com.techcode.foodcatalogue.client.feignclientinfra.RestaurantClient;
import com.techcode.foodcatalogue.client.feignclientinfra.RestaurantClient;
import com.techcode.foodcatalogue.dto.FoodCataloguePage;
import com.techcode.foodcatalogue.dto.FoodItemDTO;
import com.techcode.foodcatalogue.dto.Restaurant;
import com.techcode.foodcatalogue.entity.FoodItemEntity;
import com.techcode.foodcatalogue.mapper.FoodItemMapper;
import com.techcode.foodcatalogue.service.FoodItemService;
//import com.techcode.foodcatalogue.service.GenericFeignService;
import com.techcode.foodcatalogue.ui.response.BaseUIResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@Slf4j
@RefreshScope
public class FoodCatalogueBL {

    @Autowired
    private FoodItemMapper foodItemMapper;

    @Autowired
    private FoodItemService foodItemService;

    @Autowired
    private RestaurantClient restaurantClient;

//    @Autowired
//    private GenericFeignService genericFeignService;


    public BaseUIResponse saveFoodItem(@Valid FoodItemDTO foodItemDTO) {
        FoodItemEntity foodItemEntity = foodItemService.saveFoodItem(
                foodItemMapper.mapFoodItemDtoToFoodItemEntity(foodItemDTO)
        );
//        BaseUIResponse response = new BaseUIResponse();
        if (foodItemEntity!= null){

            return new BaseUIResponse();
        }
        return null;
    }




//    public FoodCataloguePage fetchRestaurantDetailsWithFoodMenu(Integer restaurantId) {
//
//
//        String baseUrl = "http://localhost:9091";
//        String path = "/restaurant/api/fetchRestaurant/" + restaurantId;
//
//        String fullUrl = baseUrl + path;
//
//        log.info("Calling external microservice: {}", fullUrl);
//
//        Object response = genericFeignService.getFromService(baseUrl, path, Map.of());
//        Gson gson = new Gson();
//
//        // Deserialize generic Object to your Restaurant class
//        Restaurant restaurant = gson.fromJson(gson.toJson(response), Restaurant.class);
//        log.info("Fetched Restaurant JSON: {}", gson.toJson(restaurant));
//
//        // Step 2️⃣: Fetch food items from local DB
//        Optional<List<FoodItemEntity>> foodItemsEntityList = foodItemService.findByRestaurantId(restaurantId);
//        List<FoodItemDTO> foodDTOs = new ArrayList<>();
//
//        if (foodItemsEntityList.isPresent()) {
//            foodDTOs = foodItemMapper.mapFoodItemEntityListToDTOList(foodItemsEntityList.get());
//        }
//        log.info("Fetched {} food items for restaurant {}", foodDTOs.size(), restaurantId);
//
//        // Step 3️⃣: Combine restaurant + food list into a response page
//        FoodCataloguePage page = new FoodCataloguePage();
//        page.setRestaurant(restaurant);
//        page.setFoodItemsList(foodDTOs);
//
//        return page;
//    }



//    @CircuitBreaker(name = "restaurantService", fallbackMethod = "restaurantFallback")
    public FoodCataloguePage fetchRestaurantDetailsWithFoodMenu(Integer restaurantId) {

        Restaurant restaurant = restaurantClient.getRestaurantById(restaurantId);

        Optional<List<FoodItemEntity>> foodItemsEntityList =
                foodItemService.findByRestaurantId(restaurantId);

        List<FoodItemDTO> foodDTOs = new ArrayList<>();

        if (foodItemsEntityList.isPresent()) {
            foodDTOs = foodItemMapper
                    .mapFoodItemEntityListToDTOList(foodItemsEntityList.get());
        }

        log.info("Food items count: {}", foodDTOs.size());

        log.info("Food items count: {}", foodDTOs.size());

        FoodCataloguePage page = new FoodCataloguePage();
        page.setRestaurant(restaurant);
        page.setFoodItemsList(foodDTOs);

        return page;
    }


//    public FoodCataloguePage restaurantFallback(Integer restaurantId, Throwable ex) {
//
//        log.error("Circuit Breaker triggered: {}", ex.getMessage());
//
//        Restaurant fallbackRestaurant = new Restaurant();
//        fallbackRestaurant.setId(0);
//        fallbackRestaurant.setRestaurantName("Unavailable Restaurant");
//        fallbackRestaurant.setAddress("N/A");
//        fallbackRestaurant.setCity("N/A");
//        fallbackRestaurant.setDescription("Fallback via Resilience4j");
//
//        List<FoodItemDTO> foodDTOs =
//                foodItemService.findByRestaurantId(restaurantId)
//                        .map(foodItemMapper::mapFoodItemEntityListToDTOList)
//                        .orElse(Collections.emptyList());
//
//        FoodCataloguePage page = new FoodCataloguePage();
//        page.setRestaurant(fallbackRestaurant);
//        page.setFoodItemsList(foodDTOs);
//
//        return page;
//    }



}
