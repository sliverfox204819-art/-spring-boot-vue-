package com.example.student.system;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ClassInfoMapper {
    @Select("SELECT * FROM class_info")
    List<ClassInfo> getAllClasses();

    @Insert("INSERT INTO class_info(name, grade_id) VALUES(#{name}, #{gradeId})")
    void addClass(ClassInfo classInfo);

    @Delete("DELETE FROM class_info WHERE grade_id = #{gradeId}")
    void deleteClassesByGradeId(Integer gradeId);

    // 【新增】：单独删除某个班级
    @Delete("DELETE FROM class_info WHERE id = #{id}")
    void deleteClass(Integer id);
}