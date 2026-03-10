package com.example.backend.mapper;

import com.example.backend.entity.Dept;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DeptMapper {

    @Select("select * from department")
    List<Dept> findAll();

    @Delete("delete from department where id = #{id}")
    void deleteById(Integer id);

    @Insert("insert into department(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    void addDept(Dept dept);

    @Select("select id, name, create_time, update_time from department where id = #{id}")
    Dept findById(Integer id);


    void update(Dept dept);
}

