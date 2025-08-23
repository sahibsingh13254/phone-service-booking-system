package com.example.Phone.Service.Booking.System.controllers;

import com.example.Phone.Service.Booking.System.dto.ApiResponse;
import com.example.Phone.Service.Booking.System.dto.ServiceDto;
import com.example.Phone.Service.Booking.System.services.ServiceCatalogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/services")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ServiceController {

    private final ServiceCatalogService serviceCatalogService;

    @PostMapping
    public ResponseEntity<ApiResponse<ServiceDto>> create(@Valid @RequestBody ServiceDto dto) {
        ServiceDto created = serviceCatalogService.create(dto);
        return ResponseEntity.ok(ApiResponse.success(created, "Service created successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ServiceDto>> get(@PathVariable Long id) {
        ServiceDto service = serviceCatalogService.get(id);
        return ResponseEntity.ok(ApiResponse.success(service));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ServiceDto>>> getAll() {
        List<ServiceDto> services = serviceCatalogService.getAll();
        return ResponseEntity.ok(ApiResponse.success(services));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<ServiceDto>>> getAllActive() {
        List<ServiceDto> services = serviceCatalogService.getAllActive();
        return ResponseEntity.ok(ApiResponse.success(services));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<ServiceDto>>> getByCategory(@PathVariable String category) {
        List<ServiceDto> services = serviceCatalogService.getByCategory(category);
        return ResponseEntity.ok(ApiResponse.success(services));
    }

    @GetMapping("/device-type/{deviceType}")
    public ResponseEntity<ApiResponse<List<ServiceDto>>> getByDeviceType(@PathVariable String deviceType) {
        List<ServiceDto> services = serviceCatalogService.getByDeviceType(deviceType);
        return ResponseEntity.ok(ApiResponse.success(services));
    }

    @GetMapping("/price-range")
    public ResponseEntity<ApiResponse<List<ServiceDto>>> getByPriceRange(
            @RequestParam Double minPrice, 
            @RequestParam Double maxPrice) {
        List<ServiceDto> services = serviceCatalogService.getByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(ApiResponse.success(services));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ServiceDto>>> searchServices(@RequestParam String searchTerm) {
        List<ServiceDto> services = serviceCatalogService.searchServices(searchTerm);
        return ResponseEntity.ok(ApiResponse.success(services));
    }

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<String>>> getAllCategories() {
        List<String> categories = serviceCatalogService.getAllCategories();
        return ResponseEntity.ok(ApiResponse.success(categories));
    }

    @GetMapping("/device-types")
    public ResponseEntity<ApiResponse<List<String>>> getAllDeviceTypes() {
        List<String> deviceTypes = serviceCatalogService.getAllDeviceTypes();
        return ResponseEntity.ok(ApiResponse.success(deviceTypes));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ServiceDto>> update(@PathVariable Long id, @Valid @RequestBody ServiceDto dto) {
        ServiceDto updated = serviceCatalogService.update(id, dto);
        return ResponseEntity.ok(ApiResponse.success(updated, "Service updated successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        serviceCatalogService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Service deleted successfully"));
    }

    @PostMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {
        serviceCatalogService.deactivate(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Service deactivated successfully"));
    }

    @PostMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<Void>> activate(@PathVariable Long id) {
        serviceCatalogService.activate(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Service activated successfully"));
    }
}
