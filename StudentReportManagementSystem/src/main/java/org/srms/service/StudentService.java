
package org.srms.service;

import org.srms.model.Student;
import org.srms.repository.StudentRepository;

import java.util.List;

public class StudentService {

    private final StudentRepository studentRepository = new StudentRepository();

    // Add new student
    public void addStudent(Student student) {

        studentRepository.save(student);
    }

    // Update existing student
    public void updateStudent(Student student) {
        studentRepository.update(student);
    }

    // Delete student by registration number
    public void deleteStudent(String registrationNumber) {
        studentRepository.delete(registrationNumber);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.getAllStudents();
    }
}
