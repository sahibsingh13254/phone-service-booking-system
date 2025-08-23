package com.example.Phone.Service.Booking.System.services;

import com.example.Phone.Service.Booking.System.dto.UserDto;
import com.example.Phone.Service.Booking.System.entities.User;
import com.example.Phone.Service.Booking.System.exceptions.NotFoundException;
import com.example.Phone.Service.Booking.System.exceptions.ValidationException;
import com.example.Phone.Service.Booking.System.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    private final ModelMapper mapper;
    private final PasswordEncoder passwordEncoder;

    public UserDto create(UserDto dto) {
        // Check if user already exists
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ValidationException("User with email " + dto.getEmail() + " already exists");
        }
        
        if (userRepository.existsByPhone(dto.getPhone())) {
            throw new ValidationException("User with phone " + dto.getPhone() + " already exists");
        }

        User user = mapper.map(dto, User.class);
        
        // Encode password if provided
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        
        // Set default role if not provided
        if (user.getRole() == null) {
            user.setRole(User.UserRole.CUSTOMER);
        }

        User saved = userRepository.save(user);
        return mapper.map(saved, UserDto.class);
    }

    public UserDto get(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found: " + id));
        return mapper.map(user, UserDto.class);
    }

    public UserDto getByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found with email: " + email));
        return mapper.map(user, UserDto.class);
    }

    public UserDto getByPhone(String phone) {
        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new NotFoundException("User not found with phone: " + phone));
        return mapper.map(user, UserDto.class);
    }

    public List<UserDto> getAll() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(user -> mapper.map(user, UserDto.class))
                .toList();
    }

    public Page<UserDto> getAllPaginated(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);
        return users.map(user -> mapper.map(user, UserDto.class));
    }

    public List<UserDto> getByRole(User.UserRole role) {
        List<User> users = userRepository.findByRole(role);
        return users.stream()
                .map(user -> mapper.map(user, UserDto.class))
                .toList();
    }

    public List<UserDto> searchUsers(String searchTerm) {
        List<User> users = userRepository.searchUsers(searchTerm);
        return users.stream()
                .map(user -> mapper.map(user, UserDto.class))
                .toList();
    }

    public UserDto update(Long id, UserDto dto) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found: " + id));

        // Check if email is being changed and if it already exists
        if (!existingUser.getEmail().equals(dto.getEmail()) && 
            userRepository.existsByEmail(dto.getEmail())) {
            throw new ValidationException("User with email " + dto.getEmail() + " already exists");
        }

        // Check if phone is being changed and if it already exists
        if (!existingUser.getPhone().equals(dto.getPhone()) && 
            userRepository.existsByPhone(dto.getPhone())) {
            throw new ValidationException("User with phone " + dto.getPhone() + " already exists");
        }

        // Update fields
        existingUser.setName(dto.getName());
        existingUser.setEmail(dto.getEmail());
        existingUser.setPhone(dto.getPhone());
        existingUser.setAddress(dto.getAddress());
        existingUser.setRole(dto.getRole());

        // Update password if provided
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        User updated = userRepository.save(existingUser);
        return mapper.map(updated, UserDto.class);
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new NotFoundException("User not found: " + id);
        }
        userRepository.deleteById(id);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public boolean existsByPhone(String phone) {
        return userRepository.existsByPhone(phone);
    }
}
