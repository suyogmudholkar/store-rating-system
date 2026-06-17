package store_rating_system.Example.repository;

import store_rating_system.Example.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreRepository
        extends JpaRepository<Store, Long> {
}