package issue_tracker.repository;

import issue_tracker.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findByUserUsername(String username);

    Optional<Issue> findByIdAndUserUsername(Long id, String username);
}