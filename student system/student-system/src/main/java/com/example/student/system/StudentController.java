package com.example.student.system;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map; // 【极其重要】：必须引入 Map 工具来接收带身份的复杂数据

@RestController
public class StudentController {

    // 用 @Resource 解决假报错问题
    @jakarta.annotation.Resource
    private StudentMapper studentMapper;

    // --- 1. 单人录入 ---
    @PostMapping("/addStudent")
    public String addStudent(@RequestBody Student student) {
        studentMapper.addStudent(student);
        return "太棒了！新学生录入成功！";
    }

    // --- 2. 批量录入（把你丢失的批量生成功能补回来） ---
    @PostMapping("/batchAddStudents")
    public String batchAddStudents(@RequestBody List<Student> students) {
        // 用 for 循环，把传过来的学生挨个交给搬运工存进数据库
        for (Student s : students) {
            studentMapper.addStudent(s);
        }
        return "⚡ 狂暴模式：成功批量为您生成了 " + students.size() + " 个学生账号！初始密码均为 123456";
    }

    // --- 3. 获取所有学生 ---
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentMapper.getAllStudents();
    }

    // --- 4. 删除学生 ---
    @DeleteMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        studentMapper.deleteStudent(id);
        return "该学生已被成功移出系统！";
    }

    // --- 5. 更新学生信息 ---
    @PutMapping("/updateStudent")
    public String updateStudent(@RequestBody Student student) {
        studentMapper.updateStudent(student);
        return "修改成功！数据已更新。";
    }

    // --- 6. 【终极修复】：带身份验证的分流登录接口 ---
    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");
        String role = loginData.get("role"); // 拿到前端网页选中的身份

        if ("admin".equals(role)) {
            // 如果选了管理员，去 admin 表查
            return studentMapper.adminLogin(username, password) > 0 ? "admin" : "error";
        } else if ("teacher".equals(role)) {
            // 如果选了教师，去 teacher 表查
            return studentMapper.teacherLogin(username, password) > 0 ? "teacher" : "error";
        } else {
            // 如果选了学生，去 student 表查
            Student s = new Student();
            s.setUsername(username);
            s.setPassword(password);
            return studentMapper.login(s) != null ? "student" : "error";
        }
    }

    // --- 7. 【全新】：学生自行修改密码通道 ---
    @PutMapping("/changePassword")
    public String changePassword(@RequestParam String username, @RequestParam String newPassword) {
        studentMapper.changePassword(username, newPassword);
        return "🔑 密码修改成功！下次请使用新密码登录。";
    }

    // --- 8. 【全新】：获取当前登录学生的个人信息 ---
    @GetMapping("/student/myInfo")
    public Student getMyInfo(@RequestParam String username) {
        return studentMapper.getStudentByUsername(username);
    }

    // --- 9. 【全新】：学生自行修改个人非关键信息 ---
    @PutMapping("/student/updateInfo")
    public String updateMyInfo(@RequestBody Student student) {
        studentMapper.updateStudent(student);
        return "保存成功！您的个人信息已更新。";
    }
}