package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.dto.HistoryDto;
import com.zll.onlineExam.pojo.Resp;

import java.util.List;

public interface HistoryService {
    Resp<Void> addHistory(HistoryDto in);
    Resp<Void> updateHistory(HistoryDto in);
    Resp<Void> deleteHistory(HistoryDto in);
    Resp<List<HistoryDto>> listHistories(HistoryDto in);
}
