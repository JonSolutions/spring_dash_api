package com.josef.dash_apis.v1.v1dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.josef.dash_apis.enums.CustomerType;
import com.josef.dash_apis.enums.Role;
import com.josef.dash_apis.models.CustomerModel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
public class v1CustomerDTO {

    @NotBlank(message = "Company name is required")
    @JsonProperty("company_name")
    private String companyName;

    @NotBlank(message = "Contact name is required")
    @JsonProperty("contact_name")
    private String contactName;

    @JsonProperty("contact_title")
    private String contactTitle;

    @JsonProperty("address")
    private String address;

    @JsonProperty("city")
    private String city;

    @JsonProperty("region")
    private String region;

    @JsonProperty("postal_code")
    private String postalCode;

    @JsonProperty("country")
    private String country;

    @JsonProperty("phone")
    private String phone;

    @Email(message = "Email is not valid")
    @JsonProperty("email")
    private String email;

    @JsonProperty("password")
    private String password;

    @JsonProperty("registration_date")
    private LocalDateTime registrationDate;

    @PositiveOrZero(message = "Credit limit cannot be negative")
    @JsonProperty("credit_limit")
    private double creditLimit;

    @Schema(description = "Customer type", example = "BUSINESS")
    @JsonProperty("customer_type")
    private CustomerType customerType;

    @Schema(description = "Role Type", example = "USER")
    @Enumerated(EnumType.STRING)
    private Role role;

    public v1CustomerDTO(CustomerModel customerModel) {
        this.companyName = customerModel.getCompanyName();
        this.contactName = customerModel.getContactName();
        this.contactTitle = customerModel.getContactTitle();
        this.address = customerModel.getAddress();
        this.city = customerModel.getCity();
        this.region = customerModel.getRegion();
        this.postalCode = customerModel.getPostalCode();
        this.country = customerModel.getCountry();
        this.phone = customerModel.getPhone();
        this.email = customerModel.getEmail();
        this.password = customerModel.getPassword();
        this.registrationDate = customerModel.getRegistrationDate();
        this.creditLimit = customerModel.getCreditLimit();
        this.customerType = customerModel.getCustomerType();
        this.role = customerModel.getRole();
    }


    public static v1CustomerDTO fromCustomerModel_toCustomerDTO(CustomerModel customerModel) {
        return new v1CustomerDTO(customerModel);
    }
}
