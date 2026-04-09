package com.example.student.system;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

@Mapper
public interface ScoreMapper {
    // 录入成绩
    @Insert("INSERT INTO score(student_id, course_id, exam_id, score_value) VALUES(#{studentId}, #{courseId}, #{examId}, #{scoreValue})")
    void addScore(Score score);

    // 查询所有成绩 (老师用)
    @Select("SELECT * FROM score")
    List<Score> getAllScores();

    // 查某一个特定学生的成绩 (嵌套查询)
    @Select("SELECT * FROM score WHERE student_id = (SELECT id FROM student WHERE username = #{username})")
    List<Score> getMyScores(String username);

    // 【查重绝招】：看看这个学生这门课是不是已经有成绩了？
    @Select("SELECT * FROM score WHERE student_id = #{studentId} AND course_id = #{courseId} AND exam_id = #{examId} LIMIT 1")
    Score checkScoreExists(Score score);

    // 【覆盖绝招】：根据查出来的分数记录ID，直接修改它的分数！
    @Update("UPDATE score SET score_value = #{scoreValue} WHERE id = #{id}")
    void updateScore(Score score);
}