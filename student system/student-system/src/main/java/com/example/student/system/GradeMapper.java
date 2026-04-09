package com.example.student.system;

import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface GradeMapper {
    @Select("SELECT * FROM grade")
    List<Grade> getAllGrades();

    @Insert("INSERT INTO grade(name) VALUES(#{name})")
    void addGrade(Grade grade);

    @Update("UPDATE grade SET name=#{name} WHERE id=#{id}")
    void updateGrade(Grade grade);

    // 【全新绝招】：彻底销毁该年级
    @Delete("DELETE FROM grade WHERE id=#{id}")
    void deleteGrade(Integer id);
}