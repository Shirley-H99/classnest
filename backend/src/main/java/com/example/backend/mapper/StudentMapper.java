package com.example.backend.mapper;

import com.example.backend.entity.Student;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<Student> get(String name, Integer degree, Integer classId);

    void deleteByIds(Integer[] ids);

    @Insert("insert into student(name, no, gender, phone, degree, class_id, id_card, is_college, address, graduation_date) values(#{name}, #{no}, #{gender}, #{phone}, #{degree}, #{classId}, #{idCard}, #{isCollege}, #{address}, #{graduationDate})")
    void add(Student student);

    @Select("select * from student where id = #{id}")
    Student getById(Integer id);
}
