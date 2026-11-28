package issue_tracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import issue_tracker.entity.Issue;
import issue_tracker.repository.IssueRepository;
import issue_tracker.service.IssueService;

@ExtendWith(MockitoExtension.class)
public class IssueServiceTest {
    
@Mock
private IssueRepository issueRepository;

@InjectMocks
private IssueService issueService;

@Test
void getAllIssuesTest() {
Issue issue = new Issue();
issue.setTitle("Login issue");

when(issueRepository.findAll()).thenReturn(java.util.List.of(issue));

java.util.List<Issue> issues = issueService.getAllIssues();

assertEquals(1, issues.size());
assertEquals("Login issue", issues.get(0).getTitle());

verify(issueRepository, times(1)).findAll();
}

@Test
void getAllIssuesEmptyTest() {

    when(issueRepository.findAll()).thenReturn(java.util.List.of());

    java.util.List<Issue> issues = issueService.getAllIssues();

    assertEquals(0, issues.size());

    verify(issueRepository, times(1)).findAll();
}
}
