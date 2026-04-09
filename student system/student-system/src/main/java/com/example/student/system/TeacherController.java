package com.example.student.system;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;

@RestController
public class TeacherController {

    @Resource
    private TeacherMapper teacherMapper;

    // --- 获取当前登录教师的个人信息 ---
    @GetMapping("/teacher/myInfo")
    public Teacher getMyInfo(@RequestParam String username) {
        return teacherMapper.getTeacherByUsername(username);
    }

    // --- 教师自行修改个人信息 (姓名、手机号等) ---
    @PutMapping("/teacher/updateInfo")
    public String updateInfo(@RequestBody Teacher teacher) {
        teacherMapper.updateTeacher(teacher);
        return "保存成功！您的个人信息已更新。";
    }
}