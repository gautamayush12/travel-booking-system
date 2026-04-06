package com.ayush.travel.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Data
public class BookingRequest {

    @NotBlank
    private String userName;

    @NotBlank
    private String source;

    @NotBlank
    private String destination;

    @Positive
    private double price;
}
