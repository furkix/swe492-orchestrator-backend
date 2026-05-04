package com.altinbas.orchestrator.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.altinbas.orchestrator.dto.RequestCreateDTO;
import com.altinbas.orchestrator.dto.StatusUpdateDTO;
import com.altinbas.orchestrator.model.Request;
import com.altinbas.orchestrator.model.RequestStatus;
import com.altinbas.orchestrator.repository.RequestRepository;

@Service
public class RequestService {

    @Autowired
    private RequestRepository repository;

    public Request createRequest(RequestCreateDTO dto) {
        Request req = new Request();
        req.setRequestTitle(dto.getRequestTitle());
        req.setRequesterName(dto.getRequesterName());
        req.setRequesterEmail(dto.getRequesterEmail());
        req.setCategory(dto.getCategory());
        req.setReferenceNumber(dto.getReferenceNumber());
        req.setDepartment(dto.getDepartment());
        req.setDocumentPath(dto.getDocumentPath());
        req.setSubmissionDate(LocalDateTime.now());
        req.setStatus(RequestStatus.PENDING);
        return repository.save(req);
    }

    public List<Request> getAllRequests() {
        return repository.findAll();
    }

    public Request getById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "Request not found: " + id));
    }

    public Request updateStatus(Long id, StatusUpdateDTO dto) {
        Request req = getById(id);
        req.setStatus(dto.getStatus());
        req.setComments(dto.getComments());
        if (dto.getStatus() == RequestStatus.APPROVED ||
            dto.getStatus() == RequestStatus.REJECTED) {
            req.setResolvedDate(LocalDateTime.now());
        }
        return repository.save(req);
    }

    public List<Request> getByStatus(RequestStatus status) {
        return repository.findByStatus(status);
    }

    public void deleteRequest(Long id) {
        repository.deleteById(id);
    }
}