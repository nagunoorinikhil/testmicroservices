package com.example.bank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(
        name = "Cards",
        description = "Schema to hold Card information"
)
public class CardsDto {


    @Schema(description = "Mobile Number of the customer", example = "8345432123")
    @NotEmpty(message = "Mobile number can not be a null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @NotEmpty(message = "Card Number can not be a null or empty")
    @Pattern(regexp="(^$|[0-9]{12})",message = "CardNumber must be 12 digits")
    @Schema(
            description = "Card Number of the customer", example = "100646930341"
    )
    private String cardNumber;

    @Schema(description = "Card Type", example = "Credit Card")
    @NotEmpty(message = "Card type can not be a null or empty")
    private String cardType;

    @Schema(description = "Total card limit", example = "100000")
    @NotNull(message = "Total limit can not be a null")
    @Positive(message = "Total card limit should be greater than zero")
    private Integer totalLimit;

    @Schema(description = "Amount used", example = "25000")
    @PositiveOrZero(message = "Total amount used should be  greater than zero")
    @NotNull(message = "Amount used can not be a null")
    private Integer amountUsed;

    @Schema(description = "Available amount", example = "75000")
    @NotNull(message = "Available amount can not be a null")
    @PositiveOrZero(message = "Total available amount should be equal or greater than zero")
    private Integer availableAmount;
}

