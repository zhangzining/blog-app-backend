package com.zll.onlineExam.service.impl;


import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.dao.HomeworkDao;
import com.zll.onlineExam.dao.QuestionDao;
import com.zll.onlineExam.dao.UserPaperScoreDao;
import com.zll.onlineExam.dao.UserQuestionAnswerDao;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.in.HomeworkDtoIn;
import com.zll.onlineExam.pojo.in.QuestionDtoIn;
import com.zll.onlineExam.pojo.in.UserPaperScoreDtoIn;
import com.zll.onlineExam.pojo.in.UserQuestionAnswerDtoIn;
import com.zll.onlineExam.pojo.out.HomeworkDtoOut;
import com.zll.onlineExam.pojo.out.QuestionDtoOut;
import com.zll.onlineExam.service.HomeworkService;
import com.zll.onlineExam.util.BeanConvertUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class HomeworkServiceImpl implements HomeworkService {
    private final HomeworkDao homeworkDao;
    private final QuestionDao questionDao;
    private final UserQuestionAnswerDao questionAnswerDao;
    private final UserPaperScoreDao paperScoreDao;

    @Override
    public Resp<Void> addHomework(HomeworkDtoIn in) {
        Resp<Void> resp = new Resp<>();

        homeworkDao.addHomework(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateHomework(HomeworkDtoIn in) {
        Resp<Void> resp = new Resp<>();

        homeworkDao.updateHomework(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteHomework(HomeworkDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setStatus(ServiceConstant.STATUS_INVALID);
        homeworkDao.updateHomework(BeanConvertUtil.beanCovertMap(in));

        // 级联删除题目
        QuestionDtoIn questionDtoIn = new QuestionDtoIn();
        questionDtoIn.setPid(in.getId());
        if (questionDao.listQuestionsCount(BeanConvertUtil.beanCovertMap(questionDtoIn))>0){
            questionDtoIn.setStatus(ServiceConstant.STATUS_INVALID);
            questionDao.updateQuestion(BeanConvertUtil.beanCovertMap(questionDtoIn));
        }

        // 级联删除用户答案
        UserQuestionAnswerDtoIn questionAnswerDtoIn = new UserQuestionAnswerDtoIn();
        questionAnswerDtoIn.setPid(in.getId());
        if (questionAnswerDao.listUserQuestionAnswersCount(BeanConvertUtil.beanCovertMap(questionAnswerDtoIn))>0){
            questionAnswerDtoIn.setStatus(ServiceConstant.STATUS_INVALID);
            questionAnswerDao.updateUserQuestionAnswer(BeanConvertUtil.beanCovertMap(questionAnswerDtoIn));
        }

        // 级联删除用户成绩
        UserPaperScoreDtoIn paperScoreDtoIn = new UserPaperScoreDtoIn();
        paperScoreDtoIn.setPid(in.getId());
        if (paperScoreDao.listUserPaperScoresCount(BeanConvertUtil.beanCovertMap(paperScoreDtoIn))>0){
            paperScoreDtoIn.setStatus(ServiceConstant.STATUS_INVALID);
            paperScoreDao.updateUserPaperScore(BeanConvertUtil.beanCovertMap(paperScoreDtoIn));
        }

        return resp;
    }

    @Override
    public Resp<List<HomeworkDtoOut>> listHomeworks(HomeworkDtoIn in) {
        Resp<List<HomeworkDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = homeworkDao.listHomeworksCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = homeworkDao.listHomework(BeanConvertUtil.beanCovertMap(in));
            List<HomeworkDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,HomeworkDtoOut.class);
            resp.setData(dtoOuts);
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
    public Resp<HomeworkDtoOut> listHomeworkQuestions(HomeworkDtoIn in) {
        Resp<HomeworkDtoOut> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = homeworkDao.listHomeworksCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = homeworkDao.listHomework(BeanConvertUtil.beanCovertMap(in));
            List<HomeworkDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,HomeworkDtoOut.class);
            HomeworkDtoOut paper = dtoOuts.get(0);
            // 查询题目
            QuestionDtoIn questionDtoIn = new QuestionDtoIn();
            questionDtoIn.setPid(paper.getId());
            questionDtoIn.setUid(in.getUid());
            int questionsCount = questionDao.listQuestionsCount(BeanConvertUtil.beanCovertMap(questionDtoIn));
            if(questionsCount > 0){
                List<Map> question = questionDao.listQuestion(BeanConvertUtil.beanCovertMap(questionDtoIn));
                List<QuestionDtoOut> questionList = BeanConvertUtil.covertBeanList(question,QuestionDtoOut.class);
                paper.setQuestions(questionList);
            }

            resp.setData(paper);
        }

        resp.setTotal(count);
        if (in.getPage() != PageDto.DEFAULT_PAGE) {
            resp.setRecords((int) Math.ceil((double) count / (double) in.getRow()));
            resp.setPage(in.getPage());
            resp.setRow(in.getRow());
        }
        return resp;
    }
}