package com.example.student.system;

public class Student {
    private Integer id;
    private String username;
    private String password;
    private String realName;
    private Integer classId;
    private Integer gradeId;
    private String phone;
    private String selectedCourses; // 【终极新增】：高中选科集合

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }
    public Integer getClassId() { return classId; }
    public void setClassId(Integer classId) { this.classId = classId; }
    public Integer getGradeId() { return gradeId; }
    public void setGradeId(Integer gradeId) { this.gradeId = gradeId; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getSelectedCourses() { return selectedCourses; }
    public void setSelectedCourses(String selectedCourses) { this.selectedCourses = selectedCourses; }
}