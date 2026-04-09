package com.example.student.system;

import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ClassCourseTeacherMapper {
    @Insert("INSERT INTO class_course_teacher(class_id, course_id, teacher_id) VALUES(#{classId}, #{courseId}, #{teacherId})")
    void assignTeacher(ClassCourseTeacher cct);

    //查询所有排课记录
    @Select("SELECT * FROM class_course_teacher")
    List<ClassCourseTeacher> getAllSchedules();

    //解除排课绑定
    @Delete("DELETE FROM class_course_teacher WHERE id = #{id}")
    void deleteSchedule(Integer id);
}