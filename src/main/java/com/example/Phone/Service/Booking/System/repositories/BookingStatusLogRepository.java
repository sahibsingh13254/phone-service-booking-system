package com.example.Phone.Service.Booking.System.repositories;

import com.example.Phone.Service.Booking.System.entities.BookingStatusLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingStatusLogRepository extends JpaRepository<BookingStatusLog, Long> {
}
