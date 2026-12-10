package issue_tracker.repository;

import issue_tracker.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    Page<Issue> findByUserUsername(String username, Pageable pageable);

    Optional<Issue> findByIdAndUserUsername(Long id, String username);
    Page<Issue> findByUserUsernameAndStatusIgnoreCase(
        String username,
        String status,
        Pageable pageable);

        Page<Issue> findByUserUsernameAndPriorityIgnoreCase(
        String username,
        String priority,
        Pageable pageable);

        Page<Issue> findByUserUsernameAndStatusIgnoreCaseAndPriorityIgnoreCase(
        String username,
        String status,
        String priority,
        Pageable pageable);
}