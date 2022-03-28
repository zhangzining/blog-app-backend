package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.in.ApproveDtoIn;
import com.zll.onlineExam.pojo.out.ApproveDtoOut;
import com.zll.onlineExam.pojo.Resp;

import java.util.List;

public interface ApproveService {
    Resp<Void> addApprove(ApproveDtoIn in);
    Resp<Void> updateApprove(ApproveDtoIn in);
    Resp<Void> deleteApprove(ApproveDtoIn in);
    Resp<List<ApproveDtoOut>> listApproves(ApproveDtoIn in);
}
