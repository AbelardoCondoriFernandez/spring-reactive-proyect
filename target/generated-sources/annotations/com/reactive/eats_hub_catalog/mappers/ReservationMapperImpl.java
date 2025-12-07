package com.reactive.eats_hub_catalog.mappers;

import com.reactive.eats_hub_catalog.collections.ReservationCollection;
import com.reactive.eats_hub_catalog.dtos.requests.ReservationRequest;
import com.reactive.eats_hub_catalog.dtos.responses.ReservationResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-06T23:32:59-0500",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.7 (Azul Systems, Inc.)"
)
@Component
public class ReservationMapperImpl implements ReservationMapper {

    @Override
    public ReservationResponse toResponse(ReservationCollection collection) {
        if ( collection == null ) {
            return null;
        }

        ReservationResponse.ReservationResponseBuilder reservationResponse = ReservationResponse.builder();

        reservationResponse.restaurantId( collection.getRestaurantId() );
        reservationResponse.customerName( collection.getCustomerName() );
        reservationResponse.partySize( collection.getPartySize() );

        reservationResponse.dateTime( collection.getDate() + ", "  + collection.getTime() );

        return reservationResponse.build();
    }

    @Override
    public ReservationCollection toCollection(ReservationRequest request) {
        if ( request == null ) {
            return null;
        }

        ReservationCollection.ReservationCollectionBuilder reservationCollection = ReservationCollection.builder();

        if ( request.getComment() != null ) {
            reservationCollection.notes( request.getComment() );
        }
        else {
            reservationCollection.notes( "" );
        }
        reservationCollection.restaurantId( request.getRestaurantId() );
        reservationCollection.customerId( request.getCustomerId() );
        reservationCollection.customerName( request.getCustomerName() );
        reservationCollection.customerEmail( request.getCustomerEmail() );
        reservationCollection.partySize( request.getPartySize() );

        ReservationCollection reservationCollectionResult = reservationCollection.build();

        splitDateTime( request, reservationCollectionResult );

        return reservationCollectionResult;
    }
}
