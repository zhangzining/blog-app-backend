package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.PaperDtoIn;
import com.zyw.zhuangdian.pojo.out.PaperDtoOut;

import java.util.List;

public interface PaperService {
    Resp<Void> addPaper(PaperDtoIn in);
    Resp<Void> updatePaper(PaperDtoIn in);
    Resp<Void> deletePaper(PaperDtoIn in);
    Resp<List<PaperDtoOut>> listPapers(PaperDtoIn in);
    Resp<PaperDtoOut> listPaperQuestions(PaperDtoIn in);
}
