package TaskManager.Repository;

import TaskManager.model.tasks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tasksRepository extends JpaRepository<tasks, Long> {
    public List<tasks> findByUserEmail(String email);
}
