package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.dao.*;
import com.zll.onlineExam.enums.MsgCode;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.dto.UserQuestionAnswerDto;
import com.zll.onlineExam.pojo.in.*;
import com.zll.onlineExam.pojo.out.PaperDtoOut;
import com.zll.onlineExam.pojo.out.QuestionDtoOut;
import com.zll.onlineExam.pojo.out.UserDtoOut;
import com.zll.onlineExam.pojo.out.UserPaperScoreDtoOut;
import com.zll.onlineExam.service.UserPaperScoreService;
import com.zll.onlineExam.util.BeanConvertUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserPaperScoreServiceImpl implements UserPaperScoreService {
    private final UserPaperScoreDao userPaperScoreDao;
    private final UserQuestionAnswerDao userQuestionAnswerDao;
    private final QuestionDao questionDao;
    private final PaperDao paperDao;
    private final UserDao userDao;

    @Override
    public Resp<Void> addUserPaperScore(UserPaperScoreDtoIn in) {
        Resp<Void> resp = new Resp<>();

        userPaperScoreDao.addUserPaperScore(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateUserPaperScore(UserPaperScoreDtoIn in) {
        Resp<Void> resp = new Resp<>();

        userPaperScoreDao.updateUserPaperScore(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteUserPaperScore(UserPaperScoreDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setStatus(ServiceConstant.STATUS_INVALID);
        userPaperScoreDao.updateUserPaperScore(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<UserPaperScoreDtoOut>> listUserPaperScores(UserPaperScoreDtoIn in) {
        Resp<List<UserPaperScoreDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = userPaperScoreDao.listUserPaperScoresCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = userPaperScoreDao.listUserPaperScore(BeanConvertUtil.beanCovertMap(in));
            List<UserPaperScoreDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,UserPaperScoreDtoOut.class);
            resp.setData(dtoOuts);
        }else{
            resp.setData(new ArrayList<>());
        }

        resp.setTotal(count);
        if (in.getPage() != PageDto.DEFAULT_PAGE) {
            resp.setRecords((int) Math.ceil((double) count / (double) in.getRow()));
            resp.setPage(in.getPage());
            resp.setRow(in.getRow());
        }
        return resp;
    }

    @Override
    public Resp<Void> computeScore(PaperDtoIn in) {
        Resp<Void> resp = new Resp<>();

        // 如果过期的试卷，不准提交
        int papersCount = paperDao.listPapersCount(BeanConvertUtil.beanCovertMap(in));
        if (papersCount != 1){
            return new Resp<>(MsgCode.MSG_REPEAT_DO_EXAM);
        }
        List<Map> paper = paperDao.listPaper(BeanConvertUtil.beanCovertMap(in));
        PaperDtoOut paperDtoOut = BeanConvertUtil.covertBeanList(paper, PaperDtoOut.class).get(0);
        LocalDate expire = LocalDate.parse(paperDtoOut.getExpireTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        if (expire.isBefore(LocalDate.now())){
            return new Resp<>(MsgCode.MSG_PAPER_EXPIRE);
        }

        // 如果有成绩记录了，不准重复提交
        UserPaperScoreDtoIn scoreDtoIn = new UserPaperScoreDtoIn();
        scoreDtoIn.setPid(in.getPid());
        scoreDtoIn.setUid(in.getUid());
        int paperScoresCount = userPaperScoreDao.listUserPaperScoresCount(BeanConvertUtil.beanCovertMap(scoreDtoIn));
        if (paperScoresCount>0){
            return new Resp<>(MsgCode.MSG_REPEAT_DO_EXAM);
        }

        // 查找试卷
        QuestionDtoIn questionDtoIn = new QuestionDtoIn();
        questionDtoIn.setPid(in.getPid());

        int questionCount = questionDao.listQuestionsCount(BeanConvertUtil.beanCovertMap(questionDtoIn));
        if (in.getUserAnswers().size() != questionCount){
            resp.setMsg("答题数量不符合");
            resp.setCode(MsgCode.MSG_ERROR.getCode());
            return resp;
        }

        // 查找并比较题目与答案
        List<Map> questions = questionDao.listQuestion(BeanConvertUtil.beanCovertMap(questionDtoIn));
        List<QuestionDtoOut> questionDtoOuts = BeanConvertUtil.covertBeanList(questions,QuestionDtoOut.class);
        List<UserQuestionAnswerDtoIn> userAnswers = in.getUserAnswers();
        // 通过 题目id排序
        questionDtoOuts = questionDtoOuts.stream().sorted(Comparator.comparingLong(QuestionDtoOut::getQid)).collect(Collectors.toList());
        userAnswers = userAnswers.stream().sorted(Comparator.comparingLong(UserQuestionAnswerDto::getQid)).collect(Collectors.toList());
        // 同步判断正确与否并设置正确与否
        int correctCount = 0;
        double totalScore = 0;
        for (int i = 0; i < userAnswers.size(); i++) {
            boolean isCorrect = false;
            if ("fill".equals(questionDtoOuts.get(i).getType()) && questionDtoOuts.get(i).getOption1().equals(userAnswers.get(i).getAnswer())){
                isCorrect = true;
            }else if (questionDtoOuts.get(i).getAnswers().equals(userAnswers.get(i).getAnswer())){
                isCorrect = true;
            }

            if(isCorrect){
                // 答对了
                userAnswers.get(i).setIsCorrect(ServiceConstant.IS_CORRECT);
                correctCount++;
                totalScore+=Double.parseDouble(questionDtoOuts.get(i).getScore());
            } else{
                // 答错了
                userAnswers.get(i).setIsCorrect(ServiceConstant.IS_NOT_CORRECT);
            }
        }
        in.setUserAnswers(userAnswers);
        // 记录答案
        userQuestionAnswerDao.addUserQuestionAnswers(BeanConvertUtil.beanCovertMap(in));
        // 记录总成绩

        scoreDtoIn.setCorrectCount(correctCount);
        scoreDtoIn.setTotalScore(String.valueOf(totalScore));
        scoreDtoIn.setCostTime(in.getCostTime());
        userPaperScoreDao.addUserPaperScore(BeanConvertUtil.beanCovertMap(scoreDtoIn));

        // 以用户作对题数加积分
        UserDtoIn userDtoIn = new UserDtoIn();
        userDtoIn.setUid(in.getUid());
        int userCount = userDao.listUsersCount(BeanConvertUtil.beanCovertMap(in));
        if(userCount > 0){
            List<UserDtoOut> userDtoOuts = BeanConvertUtil.covertBeanList(userDao.listUsers(BeanConvertUtil.beanCovertMap(userDtoIn)),UserDtoOut.class);
            UserDtoOut user = userDtoOuts.get(0);
            user.setScore(String.valueOf(Integer.parseInt(user.getScore())+scoreDtoIn.getCorrectCount()));
            user.setTotalScore(String.valueOf(Integer.parseInt(user.getTotalScore())+scoreDtoIn.getCorrectCount()));
            userDao.updateUser(BeanConvertUtil.beanCovertMap(user));
        }else{
            return new Resp<>(MsgCode.MSG_USER_NOT_EXIST);
        }
        return resp;
    }
}