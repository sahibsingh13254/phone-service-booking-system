package com.example.Phone.Service.Booking.System.services;

import com.example.Phone.Service.Booking.System.dto.ServiceDto;
import com.example.Phone.Service.Booking.System.exceptions.NotFoundException;
import com.example.Phone.Service.Booking.System.repositories.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ServiceCatalogService {
    
    private final ServiceRepository serviceRepository;
    private final ModelMapper mapper;

    public ServiceDto create(ServiceDto dto) {
        com.example.Phone.Service.Booking.System.entities.Service service = mapper.map(dto, com.example.Phone.Service.Booking.System.entities.Service.class);
        com.example.Phone.Service.Booking.System.entities.Service saved = serviceRepository.save(service);
        return mapper.map(saved, ServiceDto.class);
    }

    public ServiceDto get(Long id) {
        com.example.Phone.Service.Booking.System.entities.Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Service not found: " + id));
        return mapper.map(service, ServiceDto.class);
    }

    public List<ServiceDto> getAll() {
        List<com.example.Phone.Service.Booking.System.entities.Service> services = serviceRepository.findAll();
        return services.stream()
                .map(service -> mapper.map(service, ServiceDto.class))
                .toList();
    }

    public List<ServiceDto> getAllActive() {
        List<com.example.Phone.Service.Booking.System.entities.Service> services = serviceRepository.findByIsActiveTrue();
        return services.stream()
                .map(service -> mapper.map(service, ServiceDto.class))
                .toList();
    }

    public List<ServiceDto> getByCategory(String category) {
        List<com.example.Phone.Service.Booking.System.entities.Service> services = serviceRepository.findByCategory(category);
        return services.stream()
                .map(service -> mapper.map(service, ServiceDto.class))
                .toList();
    }

    public List<ServiceDto> getByDeviceType(String deviceType) {
        List<com.example.Phone.Service.Booking.System.entities.Service> services = serviceRepository.findByDeviceType(deviceType);
        return services.stream()
                .map(service -> mapper.map(service, ServiceDto.class))
                .toList();
    }

    public List<ServiceDto> getByPriceRange(Double minPrice, Double maxPrice) {
        List<com.example.Phone.Service.Booking.System.entities.Service> services = serviceRepository.findByPriceBetween(minPrice, maxPrice);
        return services.stream()
                .map(service -> mapper.map(service, ServiceDto.class))
                .toList();
    }

    public List<ServiceDto> searchServices(String searchTerm) {
        List<com.example.Phone.Service.Booking.System.entities.Service> services = serviceRepository.searchActiveServices(searchTerm);
        return services.stream()
                .map(service -> mapper.map(service, ServiceDto.class))
                .toList();
    }

    public List<String> getAllCategories() {
        return serviceRepository.findAllActiveCategories();
    }

    public List<String> getAllDeviceTypes() {
        return serviceRepository.findAllActiveDeviceTypes();
    }

    public ServiceDto update(Long id, ServiceDto dto) {
        com.example.Phone.Service.Booking.System.entities.Service existingService = serviceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Service not found: " + id));

        existingService.setName(dto.getName());
        existingService.setDescription(dto.getDescription());
        existingService.setPrice(dto.getPrice());
        existingService.setCategory(dto.getCategory());
        existingService.setDeviceType(dto.getDeviceType());
        existingService.setEstimatedDuration(dto.getEstimatedDuration());
        existingService.setIsActive(dto.getIsActive());

        com.example.Phone.Service.Booking.System.entities.Service updated = serviceRepository.save(existingService);
        return mapper.map(updated, ServiceDto.class);
    }

    public void delete(Long id) {
        if (!serviceRepository.existsById(id)) {
            throw new NotFoundException("Service not found: " + id);
        }
        serviceRepository.deleteById(id);
    }

    public void deactivate(Long id) {
        com.example.Phone.Service.Booking.System.entities.Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Service not found: " + id));
        service.setIsActive(false);
        serviceRepository.save(service);
    }

    public void activate(Long id) {
        com.example.Phone.Service.Booking.System.entities.Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Service not found: " + id));
        service.setIsActive(true);
        serviceRepository.save(service);
    }
}
