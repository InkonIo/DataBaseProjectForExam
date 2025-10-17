package kz.uib.moodleapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.uib.moodleapi.entity.Teacher;
import kz.uib.moodleapi.repository.TeacherRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }

    public int addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public int updateTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public int deleteTeacher(Long id) {
        return teacherRepository.deleteById(id);
    }

    public List<Teacher> getTeachersByDepartmentId(Long departmentId) {
        return teacherRepository.findTeachersByDepartmentId(departmentId);
    }
}
