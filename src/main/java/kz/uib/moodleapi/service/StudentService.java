package kz.uib.moodleapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.uib.moodleapi.entity.Student;
import kz.uib.moodleapi.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public int addStudent(Student student) {
        return studentRepository.save(student);
    }

    public int updateStudent(Student student) {
        return studentRepository.save(student);
    }

    public int deleteStudent(Long id) {
        return studentRepository.deleteById(id);
    }
}
