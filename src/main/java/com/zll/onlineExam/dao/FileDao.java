package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface FileDao {
    void addFile(Map in);
    void updateFile(Map in);
    List<Map> listFiles(Map in);
    int listFilesCount(Map in);
}
