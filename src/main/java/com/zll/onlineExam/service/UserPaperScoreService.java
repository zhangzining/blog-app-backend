package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.HomeworkDtoIn;
import com.zll.onlineExam.pojo.in.PaperDtoIn;
import com.zll.onlineExam.pojo.in.UserPaperScoreDtoIn;
import com.zll.onlineExam.pojo.out.UserPaperScoreDtoOut;

import java.util.List;

public interface UserPaperScoreService {
    Resp<Void> addUserPaperScore(UserPaperScoreDtoIn in);
    Resp<Void> updateUserPaperScore(UserPaperScoreDtoIn in);
    Resp<Void> deleteUserPaperScore(UserPaperScoreDtoIn in);
    Resp<List<UserPaperScoreDtoOut>> listUserPaperScores(UserPaperScoreDtoIn in);

    Resp<Void> computeScore(PaperDtoIn in);
}