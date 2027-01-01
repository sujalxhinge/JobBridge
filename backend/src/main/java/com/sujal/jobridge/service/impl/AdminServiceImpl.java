
package com.sujal.jobridge.service.impl;

import com.sujal.jobridge.dto.UserResponseDTO;
import com.sujal.jobridge.entity.User;
import com.sujal.jobridge.repository.UserRepository;
import com.sujal.jobridge.service.AdminService;
import com.sujal.jobridge.exception.ResourceNotFoundException;
import org.springframework.security.core.context.SecurityContextHolder;
import com.sujal.jobridge.exception.BusinessRuleException;
import org.springframework.stereotype.Service;
import com.sujal.jobridge.repository.ApplicationRepository;
import com.sujal.jobridge.repository.JobRepository;
import com.sujal.jobridge.mapper.JobMapper;
import com.sujal.jobridge.dto.JobResponseDTO;
import com.sujal.jobridge.entity.Job;
import java.util.List;
import com.sujal.jobridge.entity.JobStatus;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final JobMapper jobMapper;

    public AdminServiceImpl(
            UserRepository userRepository,
            ApplicationRepository applicationRepository,
            JobRepository jobRepository,
            JobMapper jobMapper) {

        this.userRepository = userRepository;
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.jobMapper = jobMapper;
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

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        // Prevent deleting own account
        if (user.getEmail().equals(email)) {
            throw new BusinessRuleException(
                    "Admin cannot delete their own account"
            );
        }

        // Check candidate applications
        if (applicationRepository.existsByCandidateId(userId)) {
            throw new BusinessRuleException(
                    "Cannot delete user because application records exist"
            );
        }

        // Check recruiter jobs
        if (jobRepository.existsByRecruiterId(userId)) {
            throw new BusinessRuleException(
                    "Cannot delete user because job listings exist"
            );
        }

        userRepository.delete(user);
    }
    @Override
    public List<JobResponseDTO> getAllJobs() {

        return jobRepository.findAll()
                .stream()
                .map(jobMapper::toDTO)
                .toList();
    }
    @Override
    public void deleteJob(Long jobId) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Job not found"));

        if (applicationRepository.existsByJobId(jobId)) {
            throw new BusinessRuleException(
                    "Cannot delete job because applications exist"
            );
        }

        jobRepository.delete(job);
    }
    @Override
    public void updateJobStatus(Long jobId, JobStatus status) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Job not found"));

        if (status == null) {
            throw new BusinessRuleException("Job status cannot be null");
        }

        job.setStatus(status);
        jobRepository.save(job);
    }
}
