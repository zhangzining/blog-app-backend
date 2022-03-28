package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface ReportDao {
    void addReport(Map in);
    void updateReport(Map in);
    List<Map> listReports(Map in);
    int listReportsCount(Map in);
}
