package com.example.internskilldemo.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateIssueRequest(
        @NotBlank(message = "title is required")
        String title,
        @NotBlank(message = "requester is required")
        String requester,
        @NotBlank(message = "description is required")
        String description
) {
}

