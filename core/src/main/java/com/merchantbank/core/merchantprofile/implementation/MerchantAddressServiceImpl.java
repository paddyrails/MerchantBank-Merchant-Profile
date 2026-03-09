package com.merchantbank.core.merchantprofile.implementation;

import com.merchantbank.common.constants.AppResult;
import com.merchantbank.common.core.MerchantAddressService;
import com.merchantbank.common.dao.MerchantAddressEntity;
import com.merchantbank.common.dto.MerchantAddressEntityReqDto;
import com.merchantbank.common.dto.MerchantAddressEntityRespDto;
import com.merchantbank.dao.MerchantAddressDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class MerchantAddressServiceImpl implements MerchantAddressService {

    @Autowired
    private MerchantAddressDao merchantAddressDao;

    @Override
    public int create(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto respDto) {
        reqDto.getEntity().setCreatedAt(LocalDateTime.now());
        reqDto.setId(UUID.randomUUID().toString());
        MerchantAddressEntity entity = this.merchantAddressDao.save(reqDto.getEntity());
        respDto.setEntity(entity);

        return AppResult.Success;
    }

    @Override
    public int update(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto respDto) {
        this.get(reqDto, respDto);
        respDto.getEntity().setAddressType(reqDto.getEntity().getAddressType());
        respDto.getEntity().setAddressLine1(reqDto.getEntity().getAddressLine1());
        respDto.getEntity().setAddressLine2(reqDto.getEntity().getAddressLine2());
        respDto.getEntity().setCity(reqDto.getEntity().getCity());
        respDto.getEntity().setState(reqDto.getEntity().getState());
        respDto.getEntity().setCountry(reqDto.getEntity().getCountry());
        respDto.getEntity().setIsDefault(reqDto.getEntity().getIsDefault());
        respDto.getEntity().setUpdatedAt(LocalDateTime.now());

        this.merchantAddressDao.save(respDto.getEntity());
        return AppResult.Success;
    }

    @Override
    public int delete(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto respDto) {
        this.get(reqDto, respDto);
        this.merchantAddressDao.delete(respDto.getEntity());
        return AppResult.Success;
    }

    @Override
    public int get(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto respDto) {
        Optional<MerchantAddressEntity> optionalMerchantAddressEntity = this.merchantAddressDao.findById(reqDto.getId());
        optionalMerchantAddressEntity.ifPresent(respDto::setEntity);
        return AppResult.Success;
    }

    @Override
    public int getAll(MerchantAddressEntityReqDto reqDto, MerchantAddressEntityRespDto respDto, Pageable pageable) {
        respDto.setEntities(this.merchantAddressDao.findAll(pageable));
        return AppResult.Success;
    }
}
