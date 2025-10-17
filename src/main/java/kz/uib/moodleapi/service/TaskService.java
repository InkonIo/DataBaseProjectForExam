package kz.uib.moodleapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.uib.moodleapi.entity.Task;
import kz.uib.moodleapi.repository.TaskRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public int addTask(Task task) {
        return taskRepository.save(task);
    }

    public int updateTask(Task task) {
        return taskRepository.save(task);
    }

    public int deleteTask(Long id) {
        return taskRepository.deleteById(id);
    }
}
