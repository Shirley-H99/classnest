package com.example.backend.mapper;

import com.example.backend.entity.Staff;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface StaffMapper {
    // This is for manully manage pages
//    @Select("select count(*) from emp e left join department d on e.dept_id = d.id")
//    Long getAmount();
//
//    @Select("select e.*, d.name deptName from emp e left join department d on e.dept_id = d.id order by e.update_time desc limit #{start}, #{pagesize}")
//    List<Staff> list(int start, int pagesize);

    @Select("select e.*, d.name from emp e left join department d on e.dept_id = d.id " +
            "where e.gender = #{gender} and e.entry_date between #{begin} and #{end} and e.name like concat('%', #{name}, '%')" +
            "order by e.update_time desc")
    List<Staff> list(String name, Integer gender, LocalDate begin, LocalDate end);

    @Options(useGeneratedKeys = true, keyProperty = "id")  // Get generated field!! Automatically into the input
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            " values(#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    void add(Staff staff);

    void deleteByIds(Integer[] ids);

    Staff findById(Integer id);

    void update(Staff staff);
}
