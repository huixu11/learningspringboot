package com.example.internskilldemo.model;

import java.time.LocalDateTime;

public class Issue {

    private Long id;
    private String title;
    private String requester;
    private String description;
    private IssueStatus status;
    private LocalDateTime createdAt;

    public Issue() {
    }

    public Issue(Long id, String title, String requester, String description, IssueStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.requester = requester;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRequester() {
        return requester;
    }

    public void setRequester(String requester) {
        this.requester = requester;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public void setStatus(IssueStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

