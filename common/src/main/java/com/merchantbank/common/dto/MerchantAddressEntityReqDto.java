package com.merchantbank.common.dto;

import com.merchantbank.common.dao.MerchantAddressEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MerchantAddressEntityReqDto {
    private String id;
    private MerchantAddressEntity entity;
}
