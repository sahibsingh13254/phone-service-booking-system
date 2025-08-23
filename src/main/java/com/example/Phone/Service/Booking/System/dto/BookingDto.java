package com.example.Phone.Service.Booking.System.dto;

import com.example.Phone.Service.Booking.System.entities.Booking;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingDto {
    private Long id;
    private Long customerId;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    
    private Long technicianId;
    private String technicianName;
    
    private Long serviceId;
    private String serviceName;
    private Double servicePrice;
    
    private Booking.BookingStatus status;
    private LocalDateTime bookingDate;
    private LocalDateTime scheduledDate;
    private LocalDateTime estimatedCompletionDate;
    private LocalDateTime actualCompletionDate;
    
    @Size(max = 500, message = "Issue description cannot exceed 500 characters")
    private String issueDescription;
    
    @Size(max = 100, message = "Device model cannot exceed 100 characters")
    private String deviceModel;
    
    @Size(max = 100, message = "Device brand cannot exceed 100 characters")
    private String deviceBrand;
    
    private BigDecimal totalAmount;
    private BigDecimal advanceAmount;
    
    @Size(max = 1000, message = "Notes cannot exceed 1000 characters")
    private String notes;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
