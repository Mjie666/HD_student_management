package com.student.seivice.impl;

import com.student.entity.Student;
import com.student.mapper.StudentMapper;
import com.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    // 注入mapper
    @Autowired
    private StudentMapper studentMapper;


    // 新增 + 年龄判断
    @Override
    public String addStudent(Student student) {
        // 年龄校验：6 ~ 100
        Integer age = student.getAge();
        if (age == null || age < 6 || age > 100) {
            return "添加失败：年龄必须在 6 - 100 之间";
        }

        // 没问题则入库
        studentMapper.add(student);
        return "添加成功";
    }


    // 修改 + 同样年龄判断
    @Override
    public String updateStudent(Student student) {
        Integer age = student.getAge();
        if (age == null || age < 6 || age > 100) {
            return "修改失败：年龄必须在 6 - 100 之间";
        }

        studentMapper.update(student);
        return "修改成功";
    }
}