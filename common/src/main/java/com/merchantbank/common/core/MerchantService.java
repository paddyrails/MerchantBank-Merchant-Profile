package com.merchantbank.common.core;

import com.merchantbank.common.dto.MerchantEntityReqDto;
import com.merchantbank.common.dto.MerchantEntityRespDto;
import org.springframework.data.domain.Pageable;

public interface MerchantService {
    public int create(MerchantEntityReqDto reqDto, MerchantEntityRespDto resDto);

    public int update(MerchantEntityReqDto reqDto, MerchantEntityRespDto resDto);

    public int delete(MerchantEntityReqDto reqDto, MerchantEntityRespDto resDto);

    public int get(MerchantEntityReqDto reqDto, MerchantEntityRespDto resDto);

    public int getAll(MerchantEntityReqDto reqDto, MerchantEntityRespDto resDto, Pageable pageable);
}
