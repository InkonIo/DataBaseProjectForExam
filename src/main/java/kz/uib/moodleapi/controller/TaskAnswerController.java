package kz.uib.moodleapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import kz.uib.moodleapi.entity.TaskAnswer;
import kz.uib.moodleapi.service.TaskAnswerService;

import java.util.List;

@RestController
@RequestMapping("/taskanswers")
public class TaskAnswerController {

    @Autowired
    private TaskAnswerService taskAnswerService;

    @GetMapping
    public List<TaskAnswer> getAllTaskAnswers() {
        return taskAnswerService.getAllTaskAnswers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskAnswer> getTaskAnswerById(@PathVariable Long id) {
        return taskAnswerService.getTaskAnswerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public int addTaskAnswer(@RequestBody TaskAnswer taskAnswer) {
        return taskAnswerService.addTaskAnswer(taskAnswer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateTaskAnswer(@PathVariable Long id, @RequestBody TaskAnswer taskAnswer) {
        taskAnswer.setId(id);
        int result = taskAnswerService.updateTaskAnswer(taskAnswer);
        if (result == 1) {
            return ResponseEntity.ok("TaskAnswer updated successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTaskAnswer(@PathVariable Long id) {
        int result = taskAnswerService.deleteTaskAnswer(id);
        if (result == 1) {
            return ResponseEntity.ok("TaskAnswer deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
