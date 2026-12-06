package issue_tracker.controller;

import issue_tracker.dto.IssueResponse;
import issue_tracker.entity.Issue;
import issue_tracker.entity.User;
import issue_tracker.repository.UserRepository;
import issue_tracker.service.IssueService;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;

import jakarta.validation.Valid;
import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
public class IssueController {

    private final IssueService issueService;
    private final UserRepository userRepository;

    public IssueController(
            IssueService issueService,
            UserRepository userRepository) {
        this.issueService = issueService;
        this.userRepository = userRepository;
    }

    @GetMapping("/api/issues")
    public Page<IssueResponse> getAllIssues(
            Principal principal,
            Pageable pageable) {

        return issueService
                .getIssuesByUsername(principal.getName(), pageable)
                .map(IssueResponse::from);
    }

    @PostMapping("/api/issues")
    public IssueResponse createIssue(
            @Valid @RequestBody Issue issue,
            Principal principal) {

        User user = userRepository
                .findByUsername(principal.getName())
                .orElseThrow(() ->
                        new java.util.NoSuchElementException("User not found"));

        issue.setUser(user);

        Issue savedIssue = issueService.createIssue(issue);

        return IssueResponse.from(savedIssue);
    }

    @GetMapping("/api/issues/{id}")
    public IssueResponse getIssueById(
            @PathVariable Long id,
            Principal principal) {

        Issue issue = issueService
                .getIssueById(id, principal.getName())
                .orElseThrow(() ->
                        new java.util.NoSuchElementException("Issue not found"));

        return IssueResponse.from(issue);
    }

    @DeleteMapping("/api/issues/{id}")
    public void deleteIssue(
            @PathVariable Long id,
            Principal principal) {

        issueService.deleteIssue(id, principal.getName());
    }

    @PutMapping("/api/issues/{id}")
    public IssueResponse updateIssue(
            @PathVariable Long id,
            @RequestBody Issue issue,
            Principal principal) {

        Issue updatedIssue = issueService
                .updateIssue(id, issue, principal.getName());

        return IssueResponse.from(updatedIssue);
    }
}