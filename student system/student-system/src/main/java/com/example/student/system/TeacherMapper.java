package com.example.student.system;

import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface TeacherMapper {
    @Select("SELECT * FROM teacher")
    List<Teacher> getAllTeachers();

    // 【修复】：加上了 phone 字段
    @Insert("INSERT INTO teacher(username, password, real_name, phone) VALUES(#{username}, #{password}, #{realName}, #{phone})")
    void addTeacher(Teacher teacher);

    // 【修复】：加上了 phone 字段
    @Update("UPDATE teacher SET username=#{username}, password=#{password}, real_name=#{realName}, phone=#{phone} WHERE id=#{id}")
    void updateTeacher(Teacher teacher);

    @Delete("DELETE FROM teacher WHERE id = #{id}")
    void deleteTeacher(Integer id);

    // 根据账号精准查找当前登录的老师
    @Select("SELECT * FROM teacher WHERE username = #{username}")
    Teacher getTeacherByUsername(String username);
}