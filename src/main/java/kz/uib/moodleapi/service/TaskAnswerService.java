package kz.uib.moodleapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.uib.moodleapi.entity.TaskAnswer;
import kz.uib.moodleapi.repository.TaskAnswerRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TaskAnswerService {

    @Autowired
    private TaskAnswerRepository taskAnswerRepository;

    public List<TaskAnswer> getAllTaskAnswers() {
        return taskAnswerRepository.findAll();
    }

    public Optional<TaskAnswer> getTaskAnswerById(Long id) {
        return taskAnswerRepository.findById(id);
    }

    public int addTaskAnswer(TaskAnswer taskAnswer) {
        return taskAnswerRepository.save(taskAnswer);
    }

    public int updateTaskAnswer(TaskAnswer taskAnswer) {
        return taskAnswerRepository.save(taskAnswer);
    }

    public int deleteTaskAnswer(Long id) {
        return taskAnswerRepository.deleteById(id);
    }
}
