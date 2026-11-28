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

@Test
void createIssueTest() {
    Issue issue = new Issue();
    issue.setTitle("Login issue");

    when(issueRepository.save(issue)).thenReturn(issue);

    Issue savedIssue = issueService.createIssue(issue);

    assertEquals("Login issue", savedIssue.getTitle());

    verify(issueRepository, times(1)).save(issue);
}

@Test
void getIssueByIdTest() {
    Issue issue = new Issue();
    issue.setTitle("Login issue");

    when(issueRepository.findById(1L))
            .thenReturn(java.util.Optional.of(issue));

    Issue foundIssue = issueService.getIssueById(1L).get();

    assertEquals("Login issue", foundIssue.getTitle());

    verify(issueRepository, times(1)).findById(1L);
}

@Test
void deleteIssueTest() {
    doNothing().when(issueRepository).deleteById(1L);

    issueService.deleteIssue(1L);

    verify(issueRepository, times(1)).deleteById(1L);
}

@Test
void updateIssueTest() {
    Issue existingIssue = new Issue();
    existingIssue.setTitle("Old title");

    Issue updatedIssue = new Issue();
    updatedIssue.setTitle("New title");
    updatedIssue.setDescription("Updated description");
    updatedIssue.setStatus("OPEN");
    updatedIssue.setPriority("HIGH");

    when(issueRepository.findById(1L))
            .thenReturn(java.util.Optional.of(existingIssue));

    when(issueRepository.save(existingIssue))
            .thenReturn(existingIssue);

    Issue result = issueService.updateIssue(1L, updatedIssue);

    assertEquals("New title", result.getTitle());

    verify(issueRepository, times(1)).findById(1L);
    verify(issueRepository, times(1)).save(existingIssue);
}
}
