package store_rating_system.Example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponse {

    private Long totalUsers;
    private Long totalStores;
    private Long totalRatings;
}