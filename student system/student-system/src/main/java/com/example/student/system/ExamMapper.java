package com.example.student.system;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ExamMapper {
    @Select("SELECT * FROM exam")
    List<Exam> getAllExams();

    @Insert("INSERT INTO exam(name, grade_id, type) VALUES(#{name}, #{gradeId}, #{type})")
    void addExam(Exam exam);

    // 【新增】：单独删除某场考试
    @Delete("DELETE FROM exam WHERE id = #{id}")
    void deleteExam(Integer id);

    // 【新增】：一键清空年级时，连带删除该年级的所有考试记录
    @Delete("DELETE FROM exam WHERE grade_id = #{gradeId}")
    void deleteExamsByGradeId(Integer gradeId);
}