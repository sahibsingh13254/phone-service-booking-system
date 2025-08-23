package com.example.Phone.Service.Booking.System.repositories;

import com.example.Phone.Service.Booking.System.entities.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByCustomerId(Long customerId);
    
    List<Booking> findByTechnicianId(Long technicianId);
    
    List<Booking> findByStatus(Booking.BookingStatus status);
    
    List<Booking> findByCustomerIdAndStatus(Long customerId, Booking.BookingStatus status);
    
    List<Booking> findByScheduledDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT b FROM Booking b WHERE b.customer.email = :email")
    List<Booking> findByCustomerEmail(@Param("email") String email);
    
    @Query("SELECT b FROM Booking b WHERE b.customer.phone = :phone")
    List<Booking> findByCustomerPhone(@Param("phone") String phone);
    
    @Query("SELECT b FROM Booking b WHERE b.status = :status AND b.scheduledDate >= :fromDate")
    List<Booking> findUpcomingBookingsByStatus(@Param("status") Booking.BookingStatus status, @Param("fromDate") LocalDateTime fromDate);
    
    @Query("SELECT b FROM Booking b WHERE b.customer.id = :customerId ORDER BY b.createdAt DESC")
    Page<Booking> findBookingsByCustomerId(@Param("customerId") Long customerId, Pageable pageable);
    
    @Query("SELECT b FROM Booking b WHERE b.technician.id = :technicianId ORDER BY b.scheduledDate ASC")
    Page<Booking> findBookingsByTechnicianId(@Param("technicianId") Long technicianId, Pageable pageable);
    
    @Query("SELECT COUNT(b) FROM Booking b WHERE b.status = :status AND b.scheduledDate >= :fromDate")
    Long countBookingsByStatusAndDateRange(@Param("status") Booking.BookingStatus status, @Param("fromDate") LocalDateTime fromDate);
}
