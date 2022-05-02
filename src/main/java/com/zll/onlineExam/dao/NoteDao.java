package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface NoteDao {
    void addNote(Map in);
    void updateNote(Map in);
    List<Map> listNote(Map in);
    int listNotesCount(Map in);
}