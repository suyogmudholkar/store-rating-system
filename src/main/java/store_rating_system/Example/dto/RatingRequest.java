package store_rating_system.Example.dto;

import lombok.Data;

@Data
public class RatingRequest {

    private Long storeId;
    private Integer rating;
}