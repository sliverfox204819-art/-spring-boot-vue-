package com.example.student.system;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CourseMapper {
    @Select("SELECT * FROM course")
    List<Course> getAllCourses();

    @Insert("INSERT INTO course(name, grade_id) VALUES(#{name}, #{gradeId})")
    void addCourse(Course course);

    //根据年级一键删除课程 (用于毕业清空)
    @Delete("DELETE FROM course WHERE grade_id = #{gradeId}")
    void deleteCoursesByGradeId(Integer gradeId);

    // 单独删除某门课程
    @Delete("DELETE FROM course WHERE id = #{id}")
    void deleteCourse(Integer id);
}