package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface PaperDao {
    void addPaper(Map in);
    void updatePaper(Map in);
    List<Map> listPaper(Map in);
    int listPapersCount(Map in);
    int listPapersRankingCount(Map in);
    List<Map> listPaperRanking(Map in);
}
