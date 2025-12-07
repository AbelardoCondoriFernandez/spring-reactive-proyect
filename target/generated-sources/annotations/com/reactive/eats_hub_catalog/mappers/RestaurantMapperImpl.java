package com.reactive.eats_hub_catalog.mappers;

import com.reactive.eats_hub_catalog.collections.RestaurantCollection;
import com.reactive.eats_hub_catalog.dtos.responses.RestaurantResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-06T23:32:58-0500",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.7 (Azul Systems, Inc.)"
)
@Component
public class RestaurantMapperImpl implements RestaurantMapper {

    @Override
    public RestaurantResponse toResponse(RestaurantCollection collection) {
        if ( collection == null ) {
            return null;
        }

        RestaurantResponse.RestaurantResponseBuilder restaurantResponse = RestaurantResponse.builder();

        restaurantResponse.name( collection.getName() );
        restaurantResponse.address( collection.getAddress() );
        restaurantResponse.cuisineType( collection.getCuisineType() );
        restaurantResponse.priceRange( collection.getPriceRange() );
        restaurantResponse.openHours( collection.getOpenHours() );
        restaurantResponse.logoUrl( collection.getLogoUrl() );
        restaurantResponse.closeAt( collection.getCloseAt() );
        restaurantResponse.contactInfo( collection.getContactInfo() );

        restaurantResponse.globalRating( calculateGlobalRating(collection.getReviews()) );

        return restaurantResponse.build();
    }
}
