package store_rating_system.Example.repository;

import store_rating_system.Example.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RatingRepository
        extends JpaRepository<Rating, Long> {
}