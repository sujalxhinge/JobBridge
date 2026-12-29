package com.sujal.jobridge.repository;

import com.sujal.jobridge.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    boolean existsByCandidateIdAndJobId(Long candidateId, Long jobId);
    boolean existsByJobId(Long jobId);
    boolean existsByCandidateId(Long candidateId);
    List<Application> findByCandidateId(Long candidateId);
    List<Application> findByJobId(Long jobId);
}



