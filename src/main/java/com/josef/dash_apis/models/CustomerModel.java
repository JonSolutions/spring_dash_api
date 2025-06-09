package com.josef.dash_apis.models;

import com.josef.dash_apis.enums.CustomerType;
import com.josef.dash_apis.enums.Role;
import com.josef.dash_apis.v1.v1dtos.v1CustomerDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "Customer")
@Getter
@Setter
@NoArgsConstructor
public class CustomerModel {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "customer_id")
    private Long customerId;

    @NotBlank(message = "Company name is required")
    @Column(name = "company_name")
    private String companyName;

    @NotBlank(message = "Contact name is required")
    @Column(name = "contact_name")
    private String contactName;

    @Column(name = "contact_title")
    private String contactTitle;

    @Column(name = "address")
    private String address;

    @Column(name = "city")
    private String city;

    @Column(name = "region")
    private String region;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "country")
    private String country;

    @Column(name = "phone")
    private String phone;

    @Column(name = "email", unique = true)
    @Email(message = "Email is not valid")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "registration_date")
    private LocalDateTime registrationDate;

    @Column(name = "credit_limit")
    @PositiveOrZero(message = "Credit limit cannot be negative")
    private double creditLimit;

    @Schema(description = "Customer type", example = "BUSINESS")
    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type")
    private CustomerType customerType;

    @Schema(description = "Role Type", example = "USER")
    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role = Role.USER;

    public CustomerModel(v1CustomerDTO v1CustomerDTO) {
        this.companyName = v1CustomerDTO.getCompanyName();
        this.contactName = v1CustomerDTO.getContactName();
        this.contactTitle = v1CustomerDTO.getContactTitle();
        this.address = v1CustomerDTO.getAddress();
        this.city = v1CustomerDTO.getCity();
        this.region = v1CustomerDTO.getRegion();
        this.postalCode = v1CustomerDTO.getPostalCode();
        this.country = v1CustomerDTO.getCountry();
        this.phone = v1CustomerDTO.getPhone();
        this.email = v1CustomerDTO.getEmail();
        this.password = v1CustomerDTO.getPassword();
        this.registrationDate = v1CustomerDTO.getRegistrationDate() != null
                                            ? v1CustomerDTO.getRegistrationDate()
                                            : LocalDateTime.now();
        this.creditLimit = v1CustomerDTO.getCreditLimit();
        this.customerType = v1CustomerDTO.getCustomerType();
        this.role = v1CustomerDTO.getRole();
    }

    public static CustomerModel fromCustomerDTO_toCustomerModel(v1CustomerDTO v1CustomerDTO) {
        return new CustomerModel(v1CustomerDTO);
    }
}
