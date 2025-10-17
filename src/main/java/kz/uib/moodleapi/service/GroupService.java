package kz.uib.moodleapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.uib.moodleapi.entity.Group;
import kz.uib.moodleapi.entity.Student;
import kz.uib.moodleapi.repository.GroupRepository;

import java.util.List;
import java.util.Optional;

@Service
public class GroupService {

    @Autowired
    private GroupRepository groupRepository;

    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    public Optional<Group> getGroupById(Long id) {
        return groupRepository.findById(id);
    }

    public int addGroup(Group group) {
        return groupRepository.save(group);
    }

    public int updateGroup(Group group) {
        return groupRepository.save(group);
    }

    public int deleteGroup(Long id) {
        return groupRepository.deleteById(id);
    }

    public List<Student> getStudentsInGroup(Long groupId) {
        return groupRepository.findStudentsByGroupId(groupId);
    }
}
