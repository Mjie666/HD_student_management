package com.student.mapper;

import com.student.entity.Student;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface StudentMapper {
    @Select("select * from student")
    List<Student> findAll();

    @Insert("insert into student(sid,name,gender,age,class_name) values(#{sid},#{name},#{gender},#{age},#{className})")
    int add(Student student);

    @Delete("delete from student where id=#{id}")
    int delete(Integer id);

    @Update("update student set name=#{name},gender=#{gender},age=#{age},class_name=#{ className} where id=#{id}")
    int update(Student student);
}