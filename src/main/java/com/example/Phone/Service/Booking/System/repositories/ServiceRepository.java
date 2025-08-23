package com.example.Phone.Service.Booking.System.repositories;

import com.example.Phone.Service.Booking.System.entities.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    
    List<Service> findByIsActiveTrue();
    
    List<Service> findByCategory(String category);
    
    List<Service> findByDeviceType(String deviceType);
    
    List<Service> findByPriceBetween(Double minPrice, Double maxPrice);
    
    @Query("SELECT s FROM Service s WHERE s.isActive = true AND (s.name LIKE %:searchTerm% OR s.description LIKE %:searchTerm%)")
    List<Service> searchActiveServices(@Param("searchTerm") String searchTerm);
    
    @Query("SELECT DISTINCT s.category FROM Service s WHERE s.isActive = true")
    List<String> findAllActiveCategories();
    
    @Query("SELECT DISTINCT s.deviceType FROM Service s WHERE s.isActive = true")
    List<String> findAllActiveDeviceTypes();
}
