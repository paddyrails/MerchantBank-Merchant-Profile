package com.merchantbank.common.dao;

import com.merchantbank.common.constants.BusinessType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class MerchantEntity {

    @Id
    @Column(name="id")
    private String id;

    @NotBlank(message = "Business name is required")
    @Column(name="business_name")
    private String businessName;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MerchantAddressEntity> address = new ArrayList<>();

    @NotNull(message = "Business type is required")
    @Enumerated(EnumType.STRING)
    @Column(name="business_type")
    private BusinessType businessType;

    @NotBlank(message = "Tax Id is required")
    @Column(name="tax_id")
    private String taxId;

    @Email(message = "Email should be proper format")
    @NotBlank(message = "Support email is required")
    @Column(name="support_email")
    private String email;

    @Pattern(
            regexp = "^\\+?[0-9]{7,15}$",
            message = "Invalid phone number"
    )
    @NotBlank(message = "Support Phone number is required")
    @Column(name="support_phone", length = 15, nullable = false)
    private String phoneNumber;

    @Column(name="created_at")
    private LocalDateTime createdAt;

    @Column(name="updated_at")
    private LocalDateTime updatedAt;
}
