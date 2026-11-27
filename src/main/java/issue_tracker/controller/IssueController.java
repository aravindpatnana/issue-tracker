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

@RestController
public class IssueController {
 
 private final IssueService issueService; 
 
 public IssueController(IssueService issueService) {
    this.issueService = issueService;
}

@GetMapping("/api/issues")
public List<Issue> getAllIssues() {
    return issueService.getAllIssues();
}

@PostMapping("/api/issues")
public Issue createIssue(@Valid @RequestBody Issue issue) {
    return issueService.createIssue(issue);
}

@GetMapping("/api/issues/{id}")
public Issue getIssueById(@PathVariable Long id) {
    return issueService.getIssueById(id)
            .orElseThrow(() -> new java.util.NoSuchElementException("Issue not found"));
}

@DeleteMapping("/api/issues/{id}")
public void deleteIssue(@PathVariable Long id) {
    issueService.deleteIssue(id);
}

@PutMapping("/api/issues/{id}")
public Issue updateIssue(@PathVariable Long id, @RequestBody Issue issue) {
    return issueService.updateIssue(id, issue);
}
}
