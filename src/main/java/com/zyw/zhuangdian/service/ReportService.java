package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.ReportDtoIn;
import com.zyw.zhuangdian.pojo.out.ReportDtoOut;

import java.util.List;

public interface ReportService {
    Resp<Void> addReport(ReportDtoIn in);
    Resp<Void> updateReport(ReportDtoIn in);
    Resp<Void> deleteReport(ReportDtoIn in);
    Resp<List<ReportDtoOut>> listReports(ReportDtoIn in);
}
