
package com.sujal.jobridge.controller;

import com.sujal.jobridge.dto.UserResponseDTO;
import com.sujal.jobridge.service.AdminService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;
import com.sujal.jobridge.dto.JobResponseDTO;

import com.sujal.jobridge.dto.UpdateJobStatusRequest;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public List<UserResponseDTO> getAllUsers() {
        return adminService.getAllUsers();
    }
    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {

        adminService.deleteUser(userId);

        return ResponseEntity.noContent().build();
    }
    @GetMapping("/jobs")
    public ResponseEntity<List<JobResponseDTO>> getAllJobs() {
        return ResponseEntity.ok(adminService.getAllJobs());
    }
    @DeleteMapping("/jobs/{jobId}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long jobId) {
        adminService.deleteJob(jobId);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/jobs/{jobId}/status")
    public ResponseEntity<Void> updateJobStatus(
            @PathVariable Long jobId,
            @RequestBody UpdateJobStatusRequest request) {

        adminService.updateJobStatus(jobId, request.getStatus());
        return ResponseEntity.noContent().build();
    }
}
