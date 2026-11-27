package issue_tracker.service;

import issue_tracker.entity.Issue;
import issue_tracker.repository.IssueRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.NoSuchElementException;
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

public Optional<Issue> getIssueById(Long id) {
    return issueRepository.findById(id);
}

public void deleteIssue(Long id) {
    issueRepository.deleteById(id);
}

public Issue updateIssue(Long id, Issue updatedIssue) {
    Issue existingIssue = issueRepository.findById(id)
.orElseThrow(() -> new NoSuchElementException("Issue not found"));
    existingIssue.setTitle(updatedIssue.getTitle());
    existingIssue.setDescription(updatedIssue.getDescription());
    existingIssue.setStatus(updatedIssue.getStatus());
    existingIssue.setPriority(updatedIssue.getPriority());

    return issueRepository.save(existingIssue);
}
}
