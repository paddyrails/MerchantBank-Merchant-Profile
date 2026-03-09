package com.merchantbank.common.dto;

import com.merchantbank.common.dao.MerchantAddressEntity;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

@Getter
@Setter
public class MerchantAddressEntityRespDto {
    private  String id;
    private MerchantAddressEntity entity;
    private Page<MerchantAddressEntity> entities;
}
