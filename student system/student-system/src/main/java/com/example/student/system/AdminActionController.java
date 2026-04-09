package com.example.student.system;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;

@RestController
public class AdminActionController {

    @Resource private GradeMapper gradeMapper;
    @Resource private StudentMapper studentMapper;
    @Resource private TeacherMapper teacherMapper;
    @Resource private ClassInfoMapper classInfoMapper;
    @Resource private CourseMapper courseMapper;
    @Resource private ClassCourseTeacherMapper cctMapper;
    @Resource private ExamMapper examMapper;

    // --- 【全新】：终极斩草除根：彻底删除年级 ---
    @DeleteMapping("/deleteGrade/{id}")
    public String deleteGrade(@PathVariable Integer id) {
        // 1. 杀手连招：先干掉名下的所有子数据！
        studentMapper.deleteStudentsByGradeId(id);
        classInfoMapper.deleteClassesByGradeId(id);
        courseMapper.deleteCoursesByGradeId(id);
        examMapper.deleteExamsByGradeId(id);
        // 2. 最后：把年级本身从世界抹除
        gradeMapper.deleteGrade(id);
        return "💥 斩草除根！该年级及其所有关联数据已被彻底从系统中抹除！";
    }

    // --- 毕业季：仅清空年级数据，但保留年级空壳 ---
    @DeleteMapping("/clearClasses/{gradeId}")
    public String clearClasses(@PathVariable Integer gradeId) {
        studentMapper.deleteStudentsByGradeId(gradeId);
        classInfoMapper.deleteClassesByGradeId(gradeId);
        courseMapper.deleteCoursesByGradeId(gradeId);
        examMapper.deleteExamsByGradeId(gradeId);
        return "🧹 毕业清理成功！该年级下的所有数据已清空，但年级架构已保留。";
    }

    // --- 杂项单删通道 ---
    @DeleteMapping("/deleteClass/{id}")
    public String deleteClass(@PathVariable Integer id) {
        classInfoMapper.deleteClass(id); return "班级已成功删除！";
    }
    @DeleteMapping("/deleteExam/{id}")
    public String deleteExam(@PathVariable Integer id) {
        examMapper.deleteExam(id); return "考试记录已成功删除！";
    }
    @DeleteMapping("/deleteCourse/{id}")
    public String deleteCourse(@PathVariable Integer id) { courseMapper.deleteCourse(id); return "该课程已成功删除！"; }
    @DeleteMapping("/deleteSchedule/{id}")
    public String deleteSchedule(@PathVariable Integer id) { cctMapper.deleteSchedule(id); return "该排课绑定已解除！"; }

    // --- 增改查通道 ---
    @GetMapping("/schedules")
    public List<ClassCourseTeacher> getAllSchedules() { return cctMapper.getAllSchedules(); }
    @PostMapping("/assignTeacher")
    public String assignTeacher(@RequestBody ClassCourseTeacher cct) { cctMapper.assignTeacher(cct); return "排课成功！"; }
    @PostMapping("/addGrade")
    public String addGrade(@RequestBody Grade grade) { gradeMapper.addGrade(grade); return "年级设立成功！"; }
    @PutMapping("/updateGrade")
    public String updateGrade(@RequestBody Grade grade) { gradeMapper.updateGrade(grade); return "年级更名成功！"; }
    @GetMapping("/teachers")
    public List<Teacher> getAllTeachers() { return teacherMapper.getAllTeachers(); }
    @PostMapping("/addTeacher")
    public String addTeacher(@RequestBody Teacher teacher) { teacherMapper.addTeacher(teacher); return "教师生成成功！"; }
    @PutMapping("/updateTeacher")
    public String updateTeacher(@RequestBody Teacher teacher) { teacherMapper.updateTeacher(teacher); return "教师信息更新成功！"; }
    @DeleteMapping("/deleteTeacher/{id}")
    public String deleteTeacher(@PathVariable Integer id) { teacherMapper.deleteTeacher(id); return "教师账号已注销！"; }
    @PostMapping("/batchAddTeachers")
    public String batchAddTeachers(@RequestBody List<Teacher> teachers) { for (Teacher t : teachers) { teacherMapper.addTeacher(t); } return "批量生成成功！"; }
    @PostMapping("/addClass")
    public String addClass(@RequestBody ClassInfo classInfo) { classInfoMapper.addClass(classInfo); return "班级创建成功！"; }
    @PostMapping("/addCourse")
    public String addCourse(@RequestBody Course course) { courseMapper.addCourse(course); return "课程设置成功！"; }
    @GetMapping("/exams")
    public List<Exam> getAllExams() { return examMapper.getAllExams(); }
    @PostMapping("/addExam")
    public String addExam(@RequestBody Exam exam) { examMapper.addExam(exam); return "统考发布成功！"; }
}