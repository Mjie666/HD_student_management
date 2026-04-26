package com.student.controller;

import com.student.entity.Student;
import com.student.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;
import com.student.service.StudentService;

@RestController // 后端控制器
@RequestMapping("/api/student") // 访问地址
@CrossOrigin // 跨域注解：允许前端html网页访问后端

public class StudentController {

    @Resource
    private StudentMapper studentMapper;

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> getAll() {
        return studentMapper.findAll();
    }
    @PostMapping
    public String add(@RequestBody Student student){
        // 交给service处理（包含判断）
        return studentService.addStudent(student);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        studentMapper.delete(id);
        return "success";
    }

    @PutMapping
    public String update(@RequestBody Student student){
        return studentService.updateStudent(student);
    }
}