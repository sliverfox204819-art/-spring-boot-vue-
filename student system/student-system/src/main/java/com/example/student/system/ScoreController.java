package com.example.student.system;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;

@RestController
public class ScoreController {

    @Resource
    private ScoreMapper scoreMapper;

    // 【核心升级】：带智能判断的成绩录入/修改通道
    @PostMapping("/addScore")
    public String addScore(@RequestBody Score score) {
        // 1. 先让搬运工去查一下：之前有没有这条成绩记录？
        Score existingScore = scoreMapper.checkScoreExists(score);

        if (existingScore != null) {
            // 2. 如果查到了 (不为 null) -> 说明是来修改成绩的！
            score.setId(existingScore.getId()); // 把查到的旧记录编号赋给新对象，告诉数据库要改哪一行
            scoreMapper.updateScore(score);     // 执行覆盖操作
            return "♻️ 覆盖成功！该同学的成绩已更新为最新分数！";
        } else {
            // 3. 如果没查到 (为 null) -> 说明是第一次打分！
            scoreMapper.addScore(score);        // 执行插入操作
            return "✅ 太棒了！新成绩录入成功！";
        }
    }

    @GetMapping("/scores")
    public List<Score> getAllScores() {
        return scoreMapper.getAllScores();
    }

    @GetMapping("/myScores")
    public List<Score> getMyScores(@RequestParam String username) {
        return scoreMapper.getMyScores(username);
    }
}