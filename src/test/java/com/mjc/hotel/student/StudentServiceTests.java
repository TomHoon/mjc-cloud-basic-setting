package com.mjc.hotel.student;

import com.mjc.hotel.student.entity.Student;
import com.mjc.hotel.student.repository.StudentRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StudentServiceTests {

    @Autowired
    private StudentRepository studentRepository;


    @Test
    @DisplayName("Student 테스트 데이터 추가")
    public void addTestData() {
        Student s = Student.builder()
                .name("이동훈")
                .grade("2")
                .build();
        studentRepository.save(s);

    }
}
