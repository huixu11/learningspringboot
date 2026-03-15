package com.example.internskilldemo.dto;

import com.example.internskilldemo.model.IssueStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(
        @NotNull(message = "status is required")
        IssueStatus status
) {
}

