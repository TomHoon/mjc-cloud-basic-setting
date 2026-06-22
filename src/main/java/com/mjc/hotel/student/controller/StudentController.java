package com.mjc.hotel.student.controller;

import com.mjc.hotel.student.entity.Student;
import com.mjc.hotel.student.mapper.StudentMapper;
import com.mjc.hotel.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @GetMapping("/student")
    public List<Student> getStudentList() {
//        return studentRepository.findAll();
        return studentMapper.getStudentList();
    }

}
