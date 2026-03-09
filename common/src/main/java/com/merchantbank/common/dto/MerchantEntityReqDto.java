package com.merchantbank.common.dto;

import com.merchantbank.common.dao.MerchantEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MerchantEntityReqDto {
    private String id;
    private MerchantEntity entity;
}
