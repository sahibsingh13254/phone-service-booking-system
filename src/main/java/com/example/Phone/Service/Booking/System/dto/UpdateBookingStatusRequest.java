package com.example.Phone.Service.Booking.System.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateBookingStatusRequest {
    @NotBlank
    private String status;
}
