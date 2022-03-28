package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface UserPaperScoreDao {
    void addUserPaperScore(Map in);
    void updateUserPaperScore(Map in);
    List<Map> listUserPaperScore(Map in);
    int listUserPaperScoresCount(Map in);
}