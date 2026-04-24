package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.LoginRequest;
import com.sproutlogic.backend.dto.UserDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.entity.User;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.UserRepository;
import com.sproutlogic.backend.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    @Override
    public UserDto registerUser(UserDto userDto) {
        if (userRepository.findByEmail(userDto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email is already registered!");
        }

        User user = new User();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setPhone(userDto.getPhone());
        user.setRole(userDto.getRole());
        user.setLocation(userDto.getLocation());
        user.setSoilType(userDto.getSoilType());
        user.setFarmDetails(userDto.getFarmDetails());
        
        User savedUser = userRepository.save(user);
        return mapToDto(savedUser);
    }

    @Override
    public UserDto login(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + loginRequest.getEmail()));
        if (!user.getPassword().equals(loginRequest.getPassword())) {
            throw new IllegalArgumentException("Invalid password");
        }
        return mapToDto(user);
    }

    @Override
    public UserDto getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        return mapToDto(user);
    }

    @Override
    public UserDto updateUser(Long userId, UserDto userDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        if(userDto.getPassword() != null && !userDto.getPassword().isEmpty()) {
            user.setPassword(userDto.getPassword());
        }
        user.setPhone(userDto.getPhone());
        user.setRole(userDto.getRole());
        user.setLocation(userDto.getLocation());
        user.setSoilType(userDto.getSoilType());
        user.setFarmDetails(userDto.getFarmDetails());
        User updatedUser = userRepository.save(user);
        return mapToDto(updatedUser);
    }

    @Override
    public PageResponseDto<UserDto> getAllUsers(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<User> items = userRepository.findAll(pageable);
        List<UserDto> content = items.getContent().stream().map(this::mapToDto).collect(Collectors.toList());

        return new PageResponseDto<>(content, items.getNumber(), items.getSize(),
                items.getTotalElements(), items.getTotalPages(), items.isLast());
    }

    @Override
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        userRepository.delete(user);
    }

    private UserDto mapToDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setPassword(user.getPassword());
        userDto.setPhone(user.getPhone());
        userDto.setRole(user.getRole());
        userDto.setLocation(user.getLocation());
        userDto.setSoilType(user.getSoilType());
        userDto.setFarmDetails(user.getFarmDetails());
        return userDto;
    }
}
