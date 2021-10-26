package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.ApproveDtoIn;
import com.zyw.zhuangdian.pojo.out.ApproveDtoOut;

import java.util.List;

public interface ApproveService {
    Resp<Void> addApprove(ApproveDtoIn in);
    Resp<Void> updateApprove(ApproveDtoIn in);
    Resp<Void> deleteApprove(ApproveDtoIn in);
    Resp<List<ApproveDtoOut>> listApproves(ApproveDtoIn in);
}
