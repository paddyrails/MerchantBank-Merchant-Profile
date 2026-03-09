package com.merchantbank.common.dto;

import com.merchantbank.common.dao.MerchantEntity;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

@Getter
@Setter
public class MerchantEntityRespDto {
    private String id;
    private MerchantEntity entity;
    private Page<MerchantEntity> entities;
}
