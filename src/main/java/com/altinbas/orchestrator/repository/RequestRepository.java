package com.altinbas.orchestrator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.altinbas.orchestrator.model.Request;
import com.altinbas.orchestrator.model.RequestStatus;

@Repository
public interface RequestRepository extends JpaRepository<Request, Long> {
    List<Request> findByStatus(RequestStatus status);
    List<Request> findByRequesterEmailIgnoreCase(String email);
}