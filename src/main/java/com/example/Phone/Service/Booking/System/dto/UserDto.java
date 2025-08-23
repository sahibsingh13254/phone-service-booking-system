package com.example.Phone.Service.Booking.System.dto;

import com.example.Phone.Service.Booking.System.entities.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
public class UserDto {
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Size(min = 10, max = 15, message = "Phone number must be between 10 and 15 characters")
    private String phone;

    private User.UserRole role;

    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @Size(max = 500, message = "Address cannot exceed 500 characters")
    private String address;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
