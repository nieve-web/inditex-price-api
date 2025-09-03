package com.ecommerce.apih2.price.infrastructure.adapter;

import com.ecommerce.apih2.price.domain.entity.Price;
import com.ecommerce.apih2.price.domain.port.PriceRepository;
import com.ecommerce.apih2.price.domain.vo.BrandId;
import com.ecommerce.apih2.price.domain.vo.PriceApplicationDate;
import com.ecommerce.apih2.price.domain.vo.ProductId;
import com.ecommerce.apih2.price.infrastructure.entity.PriceEntity;
import com.ecommerce.apih2.price.infrastructure.mapper.PriceMapper;
import com.ecommerce.apih2.price.infrastructure.repository.PriceJpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class PriceFinderRepositoryAdapter implements PriceRepository {

    private final PriceJpaRepository priceJpaRepository;
    private final PriceMapper priceMapper;

    public PriceFinderRepositoryAdapter(PriceJpaRepository priceJpaRepository, PriceMapper priceMapper) {
        this.priceJpaRepository = priceJpaRepository;
        this.priceMapper = priceMapper;
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Price> findByParams(PriceApplicationDate date, ProductId productId, BrandId brandId) {
        Optional<PriceEntity> result = priceJpaRepository
            .findTop1ByStartDateLessThanEqualAndEndDateGreaterThanEqualAndProductIdAndBrandIdOrderByPriorityDesc(
                date.value(), date.value(),
                productId.value(),
                brandId.value()
            );
        
        return result.map(priceMapper::toDomain);
    }
    
}
