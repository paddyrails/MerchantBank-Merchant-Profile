package com.merchantbank.common.dao;

import com.merchantbank.common.constants.AddressType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class MerchantAddressEntity {

    @Id
    @Column(name="id")
    private String id;

    @NotNull(message = "Address type cannot be null")
    @Enumerated(EnumType.STRING)
    @Column(name="address_type")
    private AddressType addressType;

    @NotBlank(message = "Address Line 1 is required")
    @Column(name = "address_line1")
    private String addressLine1;

    @NotBlank(message = "Address Line 2 is required")
    @Column(name = "address_line2")
    private String addressLine2;

    @NotBlank(message = "City is required")
    @Column(name = "city")
    private String City;

    @NotBlank(message = "State is required")
    @Column(name = "state")
    private String state;

    @NotBlank(message = "Country is required")
    @Column(name = "country")
    private String country;

    @Column(name="is_default")
    private Boolean isDefault = false;

    @Column(name="created_at")
    private LocalDateTime createdAt;

    @Column(name="updated_at")
    private LocalDateTime updatedAt;
}
