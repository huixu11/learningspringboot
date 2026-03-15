package com.example.internskilldemo.controller;

import com.example.internskilldemo.dto.CreateIssueRequest;
import com.example.internskilldemo.dto.SkillHighlight;
import com.example.internskilldemo.dto.UpdateStatusRequest;
import com.example.internskilldemo.model.Issue;
import com.example.internskilldemo.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping("/issues")
    public List<Issue> getIssues() {
        return issueService.findAll();
    }

    @PostMapping("/issues")
    @ResponseStatus(HttpStatus.CREATED)
    public Issue createIssue(@Valid @RequestBody CreateIssueRequest request) {
        return issueService.create(request);
    }

    @PatchMapping("/issues/{id}/status")
    public Issue updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest request) {
        return issueService.updateStatus(id, request);
    }

    @GetMapping("/skills")
    public List<SkillHighlight> getSkills() {
        return issueService.getSkillHighlights();
    }
}

