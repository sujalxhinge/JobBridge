package com.sujal.jobridge.dto;

import com.sujal.jobridge.entity.JobStatus;

public class UpdateJobStatusRequest {

    private JobStatus status;

    public JobStatus getStatus() {
        return status;
    }

    public void setStatus(JobStatus status) {
        this.status = status;
    }
}