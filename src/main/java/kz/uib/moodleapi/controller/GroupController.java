package kz.uib.moodleapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import kz.uib.moodleapi.entity.Group;
import kz.uib.moodleapi.entity.Student;
import kz.uib.moodleapi.service.GroupService;

import java.util.List;

@RestController
@RequestMapping("/groups")
public class GroupController {

    @Autowired
    private GroupService groupService;

    @GetMapping
    public List<Group> getAllGroups() {
        return groupService.getAllGroups();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Group> getGroupById(@PathVariable Long id) {
        return groupService.getGroupById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public int addGroup(@RequestBody Group group) {
        return groupService.addGroup(group);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateGroup(@PathVariable Long id, @RequestBody Group group) {
        group.setId(id);
        int result = groupService.updateGroup(group);
        if (result == 1) {
            return ResponseEntity.ok("Group updated successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGroup(@PathVariable Long id) {
        int result = groupService.deleteGroup(id);
        if (result == 1) {
            return ResponseEntity.ok("Group deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/students")
    public List<Student> getStudentsInGroup(@PathVariable Long id) {
        return groupService.getStudentsInGroup(id);
    }
}
