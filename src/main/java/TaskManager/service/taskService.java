package TaskManager.service;

import TaskManager.Repository.UserRepository;
import TaskManager.Repository.tasksRepository;
import TaskManager.model.TaskNotFoundException;
import TaskManager.model.User;
import TaskManager.model.tasks;
import TaskManager.model.User;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class taskService {

    @Autowired
    private tasksRepository repository;
    @Autowired
    private UserRepository userRepository;

        @Transactional(readOnly = true)
        public List<tasks> getAllTasks(){
                return repository.findAll();
        }

    @Transactional(readOnly = true)
    public tasks getTaskById(Long id){
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Transactional
    public tasks addTask(tasks task) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email);
        task.setUser(user);

        return repository.save(task);
    }

    @Transactional
    public tasks saveTask(tasks tasks){
        return repository.save(tasks);
    }
    @Transactional
    public void deleteById(Long id){
        if(repository.getById(id) == null){
            throw new TaskNotFoundException(id);
        }
        repository.deleteById(id);
    }

}
