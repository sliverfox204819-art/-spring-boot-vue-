package com.example.student.system;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.annotation.Resource;
import java.util.List;

@RestController
public class GradeController {

    @Resource
    private GradeMapper gradeMapper;
    @Resource
    private ClassInfoMapper classInfoMapper; // 新增班级搬运工
    @Resource
    private CourseMapper courseMapper;       // 新增课程搬运工

    @GetMapping("/grades")
    public List<Grade> getAllGrades() { return gradeMapper.getAllGrades(); }

    // 【新通道】：给网页发班级名单
    @GetMapping("/classes")
    public List<ClassInfo> getAllClasses() { return classInfoMapper.getAllClasses(); }

    // 【新通道】：给网页发课程名单
    @GetMapping("/courses")
    public List<Course> getAllCourses() { return courseMapper.getAllCourses(); }
}