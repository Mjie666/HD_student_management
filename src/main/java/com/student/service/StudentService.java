package com.student.service;

import com.student.entity.Student;

public interface StudentService {
    // 新增学生
    String addStudent(Student student);

    // 修改学生
    String updateStudent(Student student);
}