
package com.sujal.jobridge.service.impl;

import com.sujal.jobridge.dto.UserResponseDTO;
import com.sujal.jobridge.entity.User;
import com.sujal.jobridge.repository.UserRepository;
import com.sujal.jobridge.service.AdminService;
import com.sujal.jobridge.exception.ResourceNotFoundException;
import org.springframework.security.core.context.SecurityContextHolder;
import com.sujal.jobridge.exception.BusinessRuleException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;

    public AdminServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream()
                .map(this::mapToDTO)
                .toList();
    }

    private UserResponseDTO mapToDTO(User user) {

        UserResponseDTO dto = new UserResponseDTO();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole().name());
        dto.setCreatedAt(user.getCreatedAt());

        return dto;
    }
    @Override
    public void deleteUser(Long userId) {

        // Get currently logged-in admin email
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        // Find user to delete
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        // Prevent admin from deleting their own account
        if (user.getEmail().equals(email)) {
            throw new BusinessRuleException(
                    "Admin cannot delete their own account"
            );
        }

        // Delete user
        userRepository.delete(user);
    }
}
