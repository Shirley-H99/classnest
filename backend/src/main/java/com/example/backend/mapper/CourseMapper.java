package com.example.backend.mapper;

import com.example.backend.entity.Course;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface CourseMapper {

    @Select("select * from class where class.name like concat('%', #{name}, '%') and class.begin_date > #{begin} and class.end_date < #{end}")
    List<Course> getClass(String name, LocalDate begin, LocalDate end);

    @Delete("delete from class where class.id = #{id}")
    void deleteById(Integer id);

    @Insert("insert into class(name, room, begin_date, end_date, master_id, subject, create_time, update_time) values(#{name}, #{room}, #{beginDate}, #{endDate}, #{masterId}, #{subject}, #{createTime}, #{updateTime})")
    void insert(Course course);

    @Select("select * from class where class.id = #{id}")
    Course getById(Integer id);

    int update(Course course);

    @Select("select * from class")
    List<Course> getAll();
}
