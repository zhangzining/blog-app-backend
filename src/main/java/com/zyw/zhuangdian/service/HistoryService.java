package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.HistoryDto;

import java.util.List;

public interface HistoryService {
    Resp<Void> addHistory(HistoryDto in);
    Resp<Void> updateHistory(HistoryDto in);
    Resp<Void> deleteHistory(HistoryDto in);
    Resp<List<HistoryDto>> listHistories(HistoryDto in);
}
