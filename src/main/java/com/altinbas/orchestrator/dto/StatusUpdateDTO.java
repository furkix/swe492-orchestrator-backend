package com.altinbas.orchestrator.dto;

import com.altinbas.orchestrator.model.RequestStatus;

import jakarta.validation.constraints.NotNull;

public class StatusUpdateDTO {

    @NotNull
    private RequestStatus status;
    private String comments;

    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}