package TaskManager.controller;

import TaskManager.model.tasks;
import TaskManager.service.taskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class tasksController {

    @Autowired
    private taskService service;

    @GetMapping
    public List<tasks> getAllTasks(){
        return service.getAllTasks();
    }
    @GetMapping("/{id}")
    public tasks getTasksById(@PathVariable Long id){
        return service.getTaskById(id);
    }
    @PostMapping
    public tasks addTask(@Valid @RequestBody tasks task){
        return service.addTask(task);
    }
    @PutMapping
    public tasks savTask(@RequestBody tasks tasks){
        return service.saveTask(tasks);
    }

    @DeleteMapping("{id}")
    public void deleteTask(@PathVariable Long id){
        service.deleteById(id);
    }


}
