package com.example.Phone.Service.Booking.System.services;

import com.example.Phone.Service.Booking.System.dto.BookingDto;
import com.example.Phone.Service.Booking.System.dto.CreateBookingRequest;
import com.example.Phone.Service.Booking.System.entities.Booking;
import com.example.Phone.Service.Booking.System.entities.User;
import com.example.Phone.Service.Booking.System.exceptions.NotFoundException;
import com.example.Phone.Service.Booking.System.exceptions.ValidationException;
import com.example.Phone.Service.Booking.System.repositories.BookingRepository;
import com.example.Phone.Service.Booking.System.repositories.ServiceRepository;
import com.example.Phone.Service.Booking.System.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingService {
    
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ServiceRepository serviceRepository;
    private final ModelMapper mapper;

    public BookingDto create(CreateBookingRequest request) {
        // Check if user exists, if not create one
        User customer = userRepository.findByEmail(request.getCustomerEmail())
                .orElseGet(() -> createCustomerFromRequest(request));

        // Get the service
        com.example.Phone.Service.Booking.System.entities.Service service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new NotFoundException("Service not found: " + request.getServiceId()));

        // Create booking
        Booking booking = Booking.builder()
                .customer(customer)
                .service(service)
                .status(Booking.BookingStatus.PENDING)
                .issueDescription(request.getIssueDescription())
                .deviceModel(request.getDeviceModel())
                .deviceBrand(request.getDeviceBrand())
                .scheduledDate(request.getScheduledDate())
                .notes(request.getNotes())
                .totalAmount(BigDecimal.valueOf(service.getPrice()))
                .build();

        Booking saved = bookingRepository.save(booking);
        return mapToDto(saved);
    }

    private User createCustomerFromRequest(CreateBookingRequest request) {
        User customer = User.builder()
                .name(request.getCustomerName())
                .email(request.getCustomerEmail())
                .phone(request.getCustomerPhone())
                .address(request.getCustomerAddress())
                .role(User.UserRole.CUSTOMER)
                .build();
        return userRepository.save(customer);
    }

    public BookingDto get(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Booking not found: " + id));
        return mapToDto(booking);
    }

    public List<BookingDto> getByCustomerEmail(String email) {
        List<Booking> bookings = bookingRepository.findByCustomerEmail(email);
        return bookings.stream()
                .map(this::mapToDto)
                .toList();
    }

    public List<BookingDto> getByCustomerPhone(String phone) {
        List<Booking> bookings = bookingRepository.findByCustomerPhone(phone);
        return bookings.stream()
                .map(this::mapToDto)
                .toList();
    }

    public List<BookingDto> getByStatus(Booking.BookingStatus status) {
        List<Booking> bookings = bookingRepository.findByStatus(status);
        return bookings.stream()
                .map(this::mapToDto)
                .toList();
    }

    public List<BookingDto> getByCustomerId(Long customerId) {
        List<Booking> bookings = bookingRepository.findByCustomerId(customerId);
        return bookings.stream()
                .map(this::mapToDto)
                .toList();
    }

    public Page<BookingDto> getByCustomerIdPaginated(Long customerId, Pageable pageable) {
        Page<Booking> bookings = bookingRepository.findBookingsByCustomerId(customerId, pageable);
        return bookings.map(this::mapToDto);
    }

    public List<BookingDto> getByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        List<Booking> bookings = bookingRepository.findByScheduledDateBetween(startDate, endDate);
        return bookings.stream()
                .map(this::mapToDto)
                .toList();
    }

    public BookingDto updateStatus(Long id, Booking.BookingStatus status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Booking not found: " + id));
        
        booking.setStatus(status);
        
        if (status == Booking.BookingStatus.COMPLETED) {
            booking.setActualCompletionDate(LocalDateTime.now());
        }
        
        Booking updated = bookingRepository.save(booking);
        return mapToDto(updated);
    }

    public BookingDto assignTechnician(Long bookingId, Long technicianId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NotFoundException("Booking not found: " + bookingId));
        
        User technician = userRepository.findById(technicianId)
                .orElseThrow(() -> new NotFoundException("Technician not found: " + technicianId));
        
        if (technician.getRole() != User.UserRole.TECHNICIAN) {
            throw new ValidationException("User is not a technician");
        }
        
        booking.setTechnician(technician);
        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        
        Booking updated = bookingRepository.save(booking);
        return mapToDto(updated);
    }

    public BookingDto updateScheduledDate(Long id, LocalDateTime newDate) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Booking not found: " + id));
        
        if (newDate.isBefore(LocalDateTime.now())) {
            throw new ValidationException("Scheduled date cannot be in the past");
        }
        
        booking.setScheduledDate(newDate);
        booking.setStatus(Booking.BookingStatus.RESCHEDULED);
        
        Booking updated = bookingRepository.save(booking);
        return mapToDto(updated);
    }

    public void cancel(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Booking not found: " + id));
        
        if (booking.getStatus() == Booking.BookingStatus.COMPLETED) {
            throw new ValidationException("Cannot cancel completed booking");
        }
        
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    public List<BookingDto> searchBookings(String searchTerm) {
        // This could be enhanced to search across multiple fields
        List<Booking> bookings = bookingRepository.findByCustomerEmail(searchTerm);
        if (bookings.isEmpty()) {
            bookings = bookingRepository.findByCustomerPhone(searchTerm);
        }
        return bookings.stream()
                .map(this::mapToDto)
                .toList();
    }

    private BookingDto mapToDto(Booking booking) {
        BookingDto dto = mapper.map(booking, BookingDto.class);
        
        // Map customer details
        if (booking.getCustomer() != null) {
            dto.setCustomerId(booking.getCustomer().getId());
            dto.setCustomerName(booking.getCustomer().getName());
            dto.setCustomerEmail(booking.getCustomer().getEmail());
            dto.setCustomerPhone(booking.getCustomer().getPhone());
        }
        
        // Map technician details
        if (booking.getTechnician() != null) {
            dto.setTechnicianId(booking.getTechnician().getId());
            dto.setTechnicianName(booking.getTechnician().getName());
        }
        
        // Map service details
        if (booking.getService() != null) {
            dto.setServiceId(booking.getService().getId());
            dto.setServiceName(booking.getService().getName());
            dto.setServicePrice(booking.getService().getPrice());
        }
        
        return dto;
    }
}
