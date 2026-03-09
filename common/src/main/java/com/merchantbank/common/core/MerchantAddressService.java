package com.merchantbank.common.core;

import com.merchantbank.common.dto.MerchantAddressEntityReqDto;
import com.merchantbank.common.dto.MerchantAddressEntityRespDto;
import org.springframework.data.domain.Pageable;

public interface MerchantAddressService {
    public int create(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto resDto);

    public int update(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto resDto);

    public int delete(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto resDto);

    public int get(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto resDto);

    public int getAll(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto resDto, Pageable pageable);
}
