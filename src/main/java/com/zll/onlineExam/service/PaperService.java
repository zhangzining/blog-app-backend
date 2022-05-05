package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.PaperDtoIn;
import com.zll.onlineExam.pojo.out.PaperDtoOut;

import java.util.List;

public interface PaperService {
    Resp<Void> addPaper(PaperDtoIn in);
    Resp<Void> updatePaper(PaperDtoIn in);
    Resp<Void> deletePaper(PaperDtoIn in);
    Resp<List<PaperDtoOut>> listPapers(PaperDtoIn in);
    Resp<PaperDtoOut> listPaperQuestions(PaperDtoIn in);
    Resp<List<PaperDtoOut>> listPaperRanking(PaperDtoIn in);

    Resp<List<PaperDtoOut>> listDonePaper(PaperDtoIn in);

    Resp<List<PaperDtoOut>> listTodoPaper(PaperDtoIn in);

}
