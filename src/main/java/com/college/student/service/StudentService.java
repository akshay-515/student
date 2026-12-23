package com.college.student.service;

import com.college.student.dto.StudentRequest;
import com.college.student.dto.StudentResponse;
import com.college.student.entity.Student;
import com.college.student.repo.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentResponse createStudent(StudentRequest studentRequest) {
        Student student = Student.builder()
                .name(studentRequest.getName())
                .age(studentRequest.getAge())
                .email(studentRequest.getEmail())
                .city(studentRequest.getCity())
                .build();
        studentRepository.save(student);

        StudentResponse studentResponse = StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .age(student.getAge())
                .email(student.getEmail())
                .city(student.getCity())
                .createdAt(student.getCreatedAt())
                .updatedAt(student.getUpdatedAt())
                .build();

        return studentResponse;
    }

    public List<StudentResponse> getAllStudents() {
        List<Student> students = studentRepository.findAll();

       List<StudentResponse> response = students.stream()
                .map(student -> StudentResponse.builder()
                        .id(student.getId())
                        .name(student.getName())
                        .age(student.getAge())
                        .email(student.getEmail())
                        .city(student.getCity())
                        .createdAt(student.getCreatedAt())
                        .updatedAt(student.getUpdatedAt())
                        .build())
               .toList();

       return response;
    }

    public StudentResponse updateStudent(StudentRequest updateRequest, Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new RuntimeException("student with id: "+id+ " not found"));

        student.setName(updateRequest.getName());
        student.setAge(updateRequest.getAge());
        student.setCity(updateRequest.getCity());
        student.setEmail(updateRequest.getEmail());

        Student updatedStudent = studentRepository.save(student);

        StudentResponse response = StudentResponse.builder()
                .id(updatedStudent.getId())
                .name(updatedStudent.getName())
                .age(updatedStudent.getAge())
                .email(updatedStudent.getEmail())
                .city(updatedStudent.getCity())
                .createdAt(updatedStudent.getCreatedAt())
                .updatedAt(updatedStudent.getCreatedAt())
                .build();

        return response;
    }
}
