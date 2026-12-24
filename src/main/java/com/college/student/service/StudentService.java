package com.college.student.service;

import com.college.student.dto.StudentRequest;
import com.college.student.dto.StudentResponse;
import com.college.student.entity.Student;
import com.college.student.repo.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    @Transactional
    public StudentResponse createStudent(StudentRequest studentRequest) {
        Student student = Student.builder()
                .name(studentRequest.getName())
                .age(studentRequest.getAge())
                .email(studentRequest.getEmail())
                .city(studentRequest.getCity())
                .build();
        Student savedStudent = studentRepository.save(student);

        return mapToResponse(savedStudent);
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {
        List<Student> students = studentRepository.findAll();

       List<StudentResponse> response = students.stream()
                .map(this::mapToResponse)
               .toList();

       return response;
    }

    @Transactional
    public StudentResponse updateStudent(StudentRequest updateRequest, Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new RuntimeException("student with id: "+id+ " not found"));

        student.setName(updateRequest.getName());
        student.setAge(updateRequest.getAge());
        student.setCity(updateRequest.getCity());
        student.setEmail(updateRequest.getEmail());

        Student updatedStudent = studentRepository.saveAndFlush(student);


        return mapToResponse(updatedStudent);
    }

    @Transactional
    public String deleteStudent(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("the student with id: "+id+" not found!!"));
        studentRepository.delete(student);
        return "the student with id: "+id+" has been deleted successfully";
    }

    private StudentResponse mapToResponse(Student student){
        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .age(student.getAge())
                .email(student.getEmail())
                .city(student.getCity())
                .createdAt(student.getCreatedAt())
                .updatedAt(student.getUpdatedAt())
                .build();

    }

}
