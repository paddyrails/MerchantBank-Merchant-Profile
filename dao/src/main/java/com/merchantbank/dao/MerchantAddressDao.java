package com.merchantbank.dao;

import com.merchantbank.common.dao.MerchantAddressEntity;
import com.merchantbank.common.dao.MerchantEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MerchantAddressDao extends JpaRepository<MerchantAddressEntity, String> {
    @Override
    @NonNull
    Optional<MerchantAddressEntity> findById(@NonNull String id);

    @Override
    @NonNull
    <S extends MerchantAddressEntity>S save(@NonNull S entity);

    @Override
    void delete(@NonNull MerchantAddressEntity  entity);
}
