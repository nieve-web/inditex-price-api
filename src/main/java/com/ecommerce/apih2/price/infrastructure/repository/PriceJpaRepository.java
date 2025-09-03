package com.ecommerce.apih2.price.infrastructure.repository;

import com.ecommerce.apih2.price.infrastructure.entity.PriceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface PriceJpaRepository extends JpaRepository<PriceEntity, Long> {

    Optional<PriceEntity> findTop1ByStartDateLessThanEqualAndEndDateGreaterThanEqualAndProductIdAndBrandIdOrderByPriorityDesc(
        LocalDateTime applicationDate1,
        LocalDateTime applicationDate2,
        Long productId,
        Integer brandId
    );
    
}
