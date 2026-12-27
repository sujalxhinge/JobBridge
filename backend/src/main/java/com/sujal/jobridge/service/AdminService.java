
package com.sujal.jobridge.service;

import com.sujal.jobridge.dto.UserResponseDTO;
import java.util.List;

public interface AdminService {

    List<UserResponseDTO> getAllUsers();
    void deleteUser(Long userId);

}
