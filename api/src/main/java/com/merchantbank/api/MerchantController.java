package com.merchantbank.api;

import com.merchantbank.common.core.MerchantService;
import com.merchantbank.common.dto.MerchantAddressEntityRespDto;
import com.merchantbank.common.dto.MerchantEntityReqDto;
import com.merchantbank.common.dto.MerchantEntityRespDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/v1/merchants", produces = "application/json")
public class MerchantController {

    @Autowired
    private MerchantService merchantService;

    @PostMapping(path = "/create")
    public ResponseEntity<MerchantEntityRespDto> create(@RequestBody MerchantEntityReqDto reqDto){
        MerchantEntityRespDto respDto = new MerchantEntityRespDto();
        this.merchantService.create(reqDto, respDto);

        return ResponseEntity.ok(respDto);
    }

    @PostMapping(path = "/update")
    public ResponseEntity<MerchantEntityRespDto> update(@RequestBody MerchantEntityReqDto reqDto){
        MerchantEntityRespDto respDto = new MerchantEntityRespDto();
        this.merchantService.update(reqDto, respDto);

        return ResponseEntity.ok(respDto);
    }

    @DeleteMapping(path="/delete/{id}")
    public ResponseEntity<MerchantEntityRespDto> delete(@PathVariable("id") String id){
        MerchantEntityReqDto reqDto = new MerchantEntityReqDto();
        MerchantEntityRespDto respDto = new MerchantEntityRespDto();
        reqDto.setId(id);
        this.merchantService.delete(reqDto, respDto);

        return  ResponseEntity.ok(respDto);
    }

    @GetMapping(path="/get/{id}")
    public ResponseEntity<MerchantEntityRespDto> get(@PathVariable("id") String id){
        MerchantEntityRespDto respDto = new MerchantEntityRespDto();
        MerchantEntityReqDto reqDto = new MerchantEntityReqDto();
        reqDto.setId(id);
        this.merchantService.get(reqDto, respDto);

        return ResponseEntity.ok(respDto);
    }

    @GetMapping(path="/getall")
    public  ResponseEntity<MerchantEntityRespDto> getAll(@PageableDefault(size = 20, sort = "createdAt")Pageable page){
        MerchantEntityRespDto respDto = new MerchantEntityRespDto();
        MerchantEntityReqDto reqDto = new MerchantEntityReqDto();
        this.merchantService.getAll(reqDto, respDto, page);

        return ResponseEntity.ok(respDto);

    }
}
