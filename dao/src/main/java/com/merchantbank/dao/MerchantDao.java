package com.merchantbank.dao;

import com.merchantbank.common.dao.MerchantEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface MerchantDao extends JpaRepository<MerchantEntity, String> {
    @Override
    @NonNull
    Optional<MerchantEntity> findById(@NonNull String id);

    @Override
    @NonNull
    <S extends MerchantEntity>S save(@NonNull S entity);

    @Override
    void delete(@NonNull MerchantEntity  entity);
}
