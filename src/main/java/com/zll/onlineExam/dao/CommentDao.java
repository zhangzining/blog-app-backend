package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface CommentDao {
    void addComment(Map in);
    void updateComment(Map in);
    List<Map> listComments(Map in);
    int listCommentsCount(Map in);
}
