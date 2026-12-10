package issue_tracker.service;

import issue_tracker.entity.Issue;
import issue_tracker.repository.IssueRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class IssueService {
  
    private final IssueRepository issueRepository;

   public IssueService(IssueRepository issueRepository) {
    this.issueRepository = issueRepository;
} 

public Issue createIssue(Issue issue) {
    return issueRepository.save(issue);
}

public List<Issue> getAllIssues() {
    return issueRepository.findAll();
}

public Page<Issue> getIssuesByUsername(String username, Pageable pageable) {
    return issueRepository.findByUserUsername(username, pageable);
}
public Page<Issue> getIssuesByUsernameAndStatus(
        String username,
        String status,
        Pageable pageable) {

    return issueRepository.findByUserUsernameAndStatusIgnoreCase(
            username, status, pageable);
}
public Page<Issue> getIssuesByUsernameAndPriority(
        String username,
        String priority,
        Pageable pageable) {
    return issueRepository.findByUserUsernameAndPriorityIgnoreCase(
            username, priority, pageable);
}

public Page<Issue> getIssuesByUsernameAndStatusAndPriority(
        String username,
        String status,
        String priority,
        Pageable pageable) {

    return issueRepository
            .findByUserUsernameAndStatusIgnoreCaseAndPriorityIgnoreCase(
                    username, status, priority, pageable);
}

public Optional<Issue> getIssueById(Long id, String username) {
    return issueRepository.findByIdAndUserUsername(id, username);
}

public void deleteIssue(Long id, String username) {
    Issue issue = issueRepository.findByIdAndUserUsername(id, username)
            .orElseThrow(() -> new NoSuchElementException("Issue not found"));

    issueRepository.delete(issue);
}

public Issue updateIssue(Long id, Issue updatedIssue, String username) {
    Issue existingIssue = issueRepository.findByIdAndUserUsername(id, username)
            .orElseThrow(() -> new NoSuchElementException("Issue not found"));

    existingIssue.setTitle(updatedIssue.getTitle());
    existingIssue.setDescription(updatedIssue.getDescription());
    existingIssue.setStatus(updatedIssue.getStatus());
    existingIssue.setPriority(updatedIssue.getPriority());

    return issueRepository.save(existingIssue);
}
}
