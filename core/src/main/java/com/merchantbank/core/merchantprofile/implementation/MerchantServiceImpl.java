package com.merchantbank.core.merchantprofile.implementation;

import com.merchantbank.common.dao.MerchantEntity;
import com.merchantbank.dao.MerchantDao;
import com.merchantbank.common.constants.AppResult;
import com.merchantbank.common.core.MerchantService;
import com.merchantbank.common.dto.MerchantEntityReqDto;
import com.merchantbank.common.dto.MerchantEntityRespDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class MerchantServiceImpl implements MerchantService {

    @Autowired
    private MerchantDao merchantDao;

    @Override
    public int create(MerchantEntityReqDto reqDto, MerchantEntityRespDto respDto) {
        reqDto.getEntity().setCreatedAt(LocalDateTime.now());
        reqDto.setId(UUID.randomUUID().toString());
        MerchantEntity entity = this.merchantDao.save(reqDto.getEntity());
        respDto.setEntity(entity);

        return AppResult.Success;
    }

    @Override
    public int update(MerchantEntityReqDto reqDto, MerchantEntityRespDto respDto) {
        this.get(reqDto, respDto);
        respDto.getEntity().setBusinessName(reqDto.getEntity().getBusinessName());
        respDto.getEntity().setBusinessType(reqDto.getEntity().getBusinessType());
        respDto.getEntity().setTaxId(reqDto.getEntity().getTaxId());
        respDto.getEntity().setEmail(reqDto.getEntity().getTaxId());
        respDto.getEntity().setPhoneNumber(reqDto.getEntity().getPhoneNumber());
        respDto.getEntity().setUpdatedAt(LocalDateTime.now());

        this.merchantDao.save(respDto.getEntity());
        return AppResult.Success;
    }

    @Override
    public int delete(MerchantEntityReqDto reqDto, MerchantEntityRespDto respDto) {
        this.get(reqDto, respDto);
        this.merchantDao.delete(respDto.getEntity());
        return AppResult.Success;
    }

    @Override
    public int get(MerchantEntityReqDto reqDto, MerchantEntityRespDto respDto) {
        Optional<MerchantEntity> optionalMerchantEntity = this.merchantDao.findById(reqDto.getId());
        optionalMerchantEntity.ifPresent(respDto::setEntity);
        return AppResult.Success;
    }

    @Override
    public int getAll(MerchantEntityReqDto reqDto, MerchantEntityRespDto respDto, Pageable pageable) {
        respDto.setEntities(this.merchantDao.findAll(pageable));
        return AppResult.Success;
    }
}
