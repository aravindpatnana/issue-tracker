package issue_tracker.controller;

import issue_tracker.entity.Issue;
import issue_tracker.service.IssueService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import jakarta.validation.Valid;
import java.security.Principal;
import issue_tracker.entity.User;
import issue_tracker.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
public class IssueController {
 
 private final IssueService issueService; 
 private final UserRepository userRepository;
 
 public IssueController(IssueService issueService, UserRepository userRepository) {
    this.issueService = issueService;
    this.userRepository = userRepository;
}

@GetMapping("/api/issues")
public Page<Issue> getAllIssues(Principal principal, Pageable pageable) {
    return issueService.getIssuesByUsername(principal.getName(), pageable);
}

@PostMapping("/api/issues")
public Issue createIssue(
        @Valid @RequestBody Issue issue,
        Principal principal) {

    User user = userRepository.findByUsername(principal.getName())
            .orElseThrow(() -> new java.util.NoSuchElementException("User not found"));

    issue.setUser(user);

    return issueService.createIssue(issue);
}

@GetMapping("/api/issues/{id}")
public Issue getIssueById(@PathVariable Long id, Principal principal) {
    return issueService.getIssueById(id, principal.getName())
            .orElseThrow(() -> new java.util.NoSuchElementException("Issue not found"));
}

@DeleteMapping("/api/issues/{id}")
public void deleteIssue(@PathVariable Long id, Principal principal) {
    issueService.deleteIssue(id, principal.getName());
}

@PutMapping("/api/issues/{id}")
public Issue updateIssue(
        @PathVariable Long id,
        @RequestBody Issue issue,
        Principal principal) {

    return issueService.updateIssue(id, issue, principal.getName());
}
}
