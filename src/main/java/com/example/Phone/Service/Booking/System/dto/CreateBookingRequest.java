package com.example.Phone.Service.Booking.System.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateBookingRequest {
    
    @NotBlank(message = "Customer name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String customerName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String customerEmail;

    @NotBlank(message = "Phone number is required")
    @Size(min = 10, max = 15, message = "Phone number must be between 10 and 15 characters")
    private String customerPhone;

    @Size(max = 500, message = "Address cannot exceed 500 characters")
    private String customerAddress;

    @NotNull(message = "Service ID is required")
    private Long serviceId;

    @Size(max = 500, message = "Issue description cannot exceed 500 characters")
    private String issueDescription;

    @Size(max = 100, message = "Device model cannot exceed 100 characters")
    private String deviceModel;

    @Size(max = 100, message = "Device brand cannot exceed 100 characters")
    private String deviceBrand;

    private LocalDateTime scheduledDate;

    @Size(max = 1000, message = "Additional notes cannot exceed 1000 characters")
    private String notes;
}
