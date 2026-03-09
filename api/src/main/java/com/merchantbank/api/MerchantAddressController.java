package com.merchantbank.api;

import com.merchantbank.common.core.MerchantAddressService;
import com.merchantbank.common.dto.MerchantAddressEntityReqDto;
import com.merchantbank.common.dto.MerchantAddressEntityRespDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/v1/merchant-addresses", produces = "applciation/json")
public class MerchantAddressController {
    @Autowired
    private MerchantAddressService merchantAddressService;

    @PostMapping(path = "/create")
    public ResponseEntity<MerchantAddressEntityRespDto> create(@RequestBody MerchantAddressEntityReqDto reqDto){
        MerchantAddressEntityRespDto respDto = new MerchantAddressEntityRespDto();
        this.merchantAddressService.create(reqDto, respDto);

        return ResponseEntity.ok(respDto);
    }

    @PostMapping(path = "/update")
    public ResponseEntity<MerchantAddressEntityRespDto> update(@RequestBody MerchantAddressEntityReqDto reqDto){
        MerchantAddressEntityRespDto respDto = new MerchantAddressEntityRespDto();
        this.merchantAddressService.update(reqDto, respDto);

        return ResponseEntity.ok(respDto);
    }

    @DeleteMapping(path="/delete/{id}")
    public ResponseEntity<MerchantAddressEntityRespDto> delete(@PathVariable("id") String id){
        MerchantAddressEntityReqDto reqDto = new MerchantAddressEntityReqDto();
        MerchantAddressEntityRespDto respDto = new MerchantAddressEntityRespDto();
        reqDto.setId(id);
        this.merchantAddressService.delete(reqDto, respDto);

        return  ResponseEntity.ok(respDto);
    }

    @GetMapping(path="/get/{id}")
    public ResponseEntity<MerchantAddressEntityRespDto> get(@PathVariable("id") String id){
        MerchantAddressEntityRespDto respDto = new MerchantAddressEntityRespDto();
        MerchantAddressEntityReqDto reqDto = new MerchantAddressEntityReqDto();
        reqDto.setId(id);
        this.merchantAddressService.get(reqDto, respDto);

        return ResponseEntity.ok(respDto);
    }

    @GetMapping(path="/getall")
    public  ResponseEntity<MerchantAddressEntityRespDto> getAll(@PageableDefault(size = 20, sort = "createdAt") Pageable page){
        MerchantAddressEntityRespDto respDto = new MerchantAddressEntityRespDto();
        MerchantAddressEntityReqDto reqDto = new MerchantAddressEntityReqDto();
        this.merchantAddressService.getAll(reqDto, respDto, page);

        return ResponseEntity.ok(respDto);

    }
}
