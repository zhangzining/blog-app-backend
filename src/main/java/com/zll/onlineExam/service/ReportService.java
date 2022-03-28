package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.in.ReportDtoIn;
import com.zll.onlineExam.pojo.out.ReportDtoOut;
import com.zll.onlineExam.pojo.Resp;

import java.util.List;

public interface ReportService {
    Resp<Void> addReport(ReportDtoIn in);
    Resp<Void> updateReport(ReportDtoIn in);
    Resp<Void> deleteReport(ReportDtoIn in);
    Resp<List<ReportDtoOut>> listReports(ReportDtoIn in);
}
