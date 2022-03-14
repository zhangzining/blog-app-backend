package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.PaperDtoIn;
import com.zyw.zhuangdian.pojo.in.UserPaperScoreDtoIn;
import com.zyw.zhuangdian.pojo.out.UserPaperScoreDtoOut;

import java.util.List;

public interface UserPaperScoreService {
    Resp<Void> addUserPaperScore(UserPaperScoreDtoIn in);
    Resp<Void> updateUserPaperScore(UserPaperScoreDtoIn in);
    Resp<Void> deleteUserPaperScore(UserPaperScoreDtoIn in);
    Resp<List<UserPaperScoreDtoOut>> listUserPaperScores(UserPaperScoreDtoIn in);

    Resp<Void> computeScore(PaperDtoIn in);
}