package com.example.Phone.Service.Booking.System.dto;

import jakarta.validation.constraints.FutureOrPresent;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateBookingRequest {
    private Long technicianId;
    @FutureOrPresent
    private LocalDateTime scheduledDate;
}
