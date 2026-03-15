package com.example.internskilldemo.service;

import com.example.internskilldemo.dto.CreateIssueRequest;
import com.example.internskilldemo.dto.SkillHighlight;
import com.example.internskilldemo.dto.UpdateStatusRequest;
import com.example.internskilldemo.model.Issue;
import com.example.internskilldemo.model.IssueStatus;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class IssueService {

    private final AtomicLong idSequence = new AtomicLong(0);
    private final Map<Long, Issue> issues = new ConcurrentHashMap<>();

    public IssueService() {
        Issue seedIssue = new Issue(
                idSequence.incrementAndGet(),
                "Customer portal login page shows stale message",
                "Operations Team",
                "The support team wants the message updated before the next release.",
                IssueStatus.OPEN,
                LocalDateTime.now().minusHours(2)
        );
        issues.put(seedIssue.getId(), seedIssue);
    }

    public List<Issue> findAll() {
        return issues.values().stream()
                .sorted(Comparator.comparing(Issue::getCreatedAt).reversed())
                .toList();
    }

    public Issue create(CreateIssueRequest request) {
        Issue issue = new Issue(
                idSequence.incrementAndGet(),
                request.title(),
                request.requester(),
                request.description(),
                IssueStatus.OPEN,
                LocalDateTime.now()
        );
        issues.put(issue.getId(), issue);
        return issue;
    }

    public Issue updateStatus(Long id, UpdateStatusRequest request) {
        Issue issue = getRequired(id);
        issue.setStatus(request.status());
        return issue;
    }

    public List<SkillHighlight> getSkillHighlights() {
        return List.of(
                new SkillHighlight(
                        "Java",
                        "Model, service, controller classes",
                        "This is where business logic and backend structure live."
                ),
                new SkillHighlight(
                        "Spring Boot",
                        "@SpringBootApplication, @RestController, @Service",
                        "Spring Boot wires the web server and JSON APIs with minimal setup."
                ),
                new SkillHighlight(
                        "REST API",
                        "/api/issues and /api/skills endpoints",
                        "Frontend and backend communicate through JSON over HTTP."
                ),
                new SkillHighlight(
                        "JavaScript",
                        "static/app.js uses fetch() and DOM updates",
                        "This is the browser side of a full-stack app."
                ),
                new SkillHighlight(
                        "Testing",
                        "IssueControllerTest with MockMvc",
                        "Teams verify endpoints before shipping changes."
                ),
                new SkillHighlight(
                        "DevOps",
                        "Dockerfile and Jenkinsfile",
                        "These files show how code can be tested and packaged automatically."
                )
        );
    }

    public void clear() {
        issues.clear();
        idSequence.set(0);
    }

    private Issue getRequired(Long id) {
        Issue issue = issues.get(id);
        if (issue == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Issue not found: " + id);
        }
        return issue;
    }
}

