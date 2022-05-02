package com.zll.onlineExam.service;


import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.NoteDtoIn;
import com.zll.onlineExam.pojo.out.NoteDtoOut;

import java.util.List;

public interface NoteService {
    Resp<Void> addNote(NoteDtoIn in);
    Resp<Void> updateNote(NoteDtoIn in);
    Resp<Void> deleteNote(NoteDtoIn in);
    Resp<List<NoteDtoOut>> listNotes(NoteDtoIn in);
}