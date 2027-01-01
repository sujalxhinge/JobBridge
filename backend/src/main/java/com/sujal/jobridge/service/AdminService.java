
package com.sujal.jobridge.service;

import com.sujal.jobridge.dto.UserResponseDTO;
import java.util.List;
import com.sujal.jobridge.dto.JobResponseDTO;

public interface AdminService {

    List<UserResponseDTO> getAllUsers();
    void deleteUser(Long userId);
    List<JobResponseDTO> getAllJobs();
    void deleteJob(Long jobId);
}
