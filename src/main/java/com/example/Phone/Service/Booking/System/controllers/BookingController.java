package com.example.Phone.Service.Booking.System.controllers;

import com.example.Phone.Service.Booking.System.dto.ApiResponse;
import com.example.Phone.Service.Booking.System.dto.BookingDto;
import com.example.Phone.Service.Booking.System.dto.CreateBookingRequest;
import com.example.Phone.Service.Booking.System.entities.Booking;
import com.example.Phone.Service.Booking.System.services.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<ApiResponse<BookingDto>> create(@Valid @RequestBody CreateBookingRequest request) {
        BookingDto created = bookingService.create(request);
        return ResponseEntity.ok(ApiResponse.success(created, "Booking created successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookingDto>> get(@PathVariable Long id) {
        BookingDto booking = bookingService.get(id);
        return ResponseEntity.ok(ApiResponse.success(booking));
    }

    @GetMapping("/customer/email/{email}")
    public ResponseEntity<ApiResponse<List<BookingDto>>> getByCustomerEmail(@PathVariable String email) {
        List<BookingDto> bookings = bookingService.getByCustomerEmail(email);
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }

    @GetMapping("/customer/phone/{phone}")
    public ResponseEntity<ApiResponse<List<BookingDto>>> getByCustomerPhone(@PathVariable String phone) {
        List<BookingDto> bookings = bookingService.getByCustomerPhone(phone);
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<List<BookingDto>>> getByCustomerId(@PathVariable Long customerId) {
        List<BookingDto> bookings = bookingService.getByCustomerId(customerId);
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }

    @GetMapping("/customer/{customerId}/paginated")
    public ResponseEntity<ApiResponse<Page<BookingDto>>> getByCustomerIdPaginated(
            @PathVariable Long customerId, 
            Pageable pageable) {
        Page<BookingDto> bookings = bookingService.getByCustomerIdPaginated(customerId, pageable);
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<BookingDto>>> getByStatus(@PathVariable String status) {
        try {
            Booking.BookingStatus bookingStatus = Booking.BookingStatus.valueOf(status.toUpperCase());
            List<BookingDto> bookings = bookingService.getByStatus(bookingStatus);
            return ResponseEntity.ok(ApiResponse.success(bookings));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error("Invalid status: " + status));
        }
    }

    @GetMapping("/date-range")
    public ResponseEntity<ApiResponse<List<BookingDto>>> getByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<BookingDto> bookings = bookingService.getByDateRange(startDate, endDate);
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse<BookingDto>> updateStatus(
            @PathVariable Long id, 
            @RequestParam String status) {
        try {
            Booking.BookingStatus bookingStatus = Booking.BookingStatus.valueOf(status.toUpperCase());
            BookingDto updated = bookingService.updateStatus(id, bookingStatus);
            return ResponseEntity.ok(ApiResponse.success(updated, "Booking status updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error("Invalid status: " + status));
        }
    }

    @PutMapping("/{id}/assign-technician")
    public ResponseEntity<ApiResponse<BookingDto>> assignTechnician(
            @PathVariable Long id, 
            @RequestParam Long technicianId) {
        BookingDto updated = bookingService.assignTechnician(id, technicianId);
        return ResponseEntity.ok(ApiResponse.success(updated, "Technician assigned successfully"));
    }

    @PutMapping("/{id}/reschedule")
    public ResponseEntity<ApiResponse<BookingDto>> updateScheduledDate(
            @PathVariable Long id, 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime newDate) {
        BookingDto updated = bookingService.updateScheduledDate(id, newDate);
        return ResponseEntity.ok(ApiResponse.success(updated, "Booking rescheduled successfully"));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<Void>> cancel(@PathVariable Long id) {
        bookingService.cancel(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Booking cancelled successfully"));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<BookingDto>>> searchBookings(@RequestParam String searchTerm) {
        List<BookingDto> bookings = bookingService.searchBookings(searchTerm);
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }
}
