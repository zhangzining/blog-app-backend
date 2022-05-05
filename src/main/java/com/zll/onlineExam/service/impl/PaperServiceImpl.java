package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.dao.PaperDao;
import com.zll.onlineExam.dao.QuestionDao;
import com.zll.onlineExam.dao.UserPaperScoreDao;
import com.zll.onlineExam.dao.UserQuestionAnswerDao;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.in.PaperDtoIn;
import com.zll.onlineExam.pojo.in.QuestionDtoIn;
import com.zll.onlineExam.pojo.in.UserPaperScoreDtoIn;
import com.zll.onlineExam.pojo.in.UserQuestionAnswerDtoIn;
import com.zll.onlineExam.pojo.out.PaperDtoOut;
import com.zll.onlineExam.pojo.out.QuestionDtoOut;
import com.zll.onlineExam.service.PaperService;
import com.zll.onlineExam.util.BeanConvertUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaperServiceImpl implements PaperService {
    private final PaperDao PaperDao;
    private final QuestionDao questionDao;
    private final UserQuestionAnswerDao questionAnswerDao;
    private final UserPaperScoreDao paperScoreDao;

    @Override
    public Resp<Void> addPaper(PaperDtoIn in) {
        Resp<Void> resp = new Resp<>();
        PaperDao.addPaper(BeanConvertUtil.beanCovertMap(in));

        return resp;
    }

    @Override
    public Resp<Void> updatePaper(PaperDtoIn in) {
        Resp<Void> resp = new Resp<>();
        PaperDao.updatePaper(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deletePaper(PaperDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setStatus(ServiceConstant.STATUS_INVALID);
        PaperDao.updatePaper(BeanConvertUtil.beanCovertMap(in));

        // 级联删除题目
        QuestionDtoIn questionDtoIn = new QuestionDtoIn();
        questionDtoIn.setPid(in.getPid());
        if (questionDao.listQuestionsCount(BeanConvertUtil.beanCovertMap(questionDtoIn))>0){
            questionDtoIn.setStatus(ServiceConstant.STATUS_INVALID);
            questionDao.updateQuestion(BeanConvertUtil.beanCovertMap(questionDtoIn));
        }

        // 级联删除用户答案
        UserQuestionAnswerDtoIn questionAnswerDtoIn = new UserQuestionAnswerDtoIn();
        questionAnswerDtoIn.setPid(in.getPid());
        if (questionAnswerDao.listUserQuestionAnswersCount(BeanConvertUtil.beanCovertMap(questionAnswerDtoIn))>0){
            questionAnswerDtoIn.setStatus(ServiceConstant.STATUS_INVALID);
            questionAnswerDao.updateUserQuestionAnswer(BeanConvertUtil.beanCovertMap(questionAnswerDtoIn));
        }

        // 级联删除用户成绩
        UserPaperScoreDtoIn paperScoreDtoIn = new UserPaperScoreDtoIn();
        paperScoreDtoIn.setPid(in.getPid());
        if (paperScoreDao.listUserPaperScoresCount(BeanConvertUtil.beanCovertMap(paperScoreDtoIn))>0){
            paperScoreDtoIn.setStatus(ServiceConstant.STATUS_INVALID);
            paperScoreDao.updateUserPaperScore(BeanConvertUtil.beanCovertMap(paperScoreDtoIn));
        }

        return resp;
    }

    @Override
    public Resp<List<PaperDtoOut>> listPapers(PaperDtoIn in) {
        Resp<List<PaperDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = PaperDao.listPapersCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = PaperDao.listPaper(BeanConvertUtil.beanCovertMap(in));
            List<PaperDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,PaperDtoOut.class);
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
    public Resp<PaperDtoOut> listPaperQuestions(PaperDtoIn in) {
        Resp<PaperDtoOut> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = PaperDao.listPapersCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = PaperDao.listPaper(BeanConvertUtil.beanCovertMap(in));
            List<PaperDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,PaperDtoOut.class);
            PaperDtoOut paper = dtoOuts.get(0);
            // 查询题目
            QuestionDtoIn questionDtoIn = new QuestionDtoIn();
            questionDtoIn.setPid(paper.getPid());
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

    @Override
    public Resp<List<PaperDtoOut>> listPaperRanking(PaperDtoIn in) {
        Resp<List<PaperDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = PaperDao.listPapersRankingCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = PaperDao.listPaperRanking(BeanConvertUtil.beanCovertMap(in));
            List<PaperDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,PaperDtoOut.class);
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
    public Resp<List<PaperDtoOut>> listDonePaper(PaperDtoIn in) {
        Resp<List<PaperDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = PaperDao.listDonePapersCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = PaperDao.listDonePaper(BeanConvertUtil.beanCovertMap(in));
            List<PaperDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,PaperDtoOut.class);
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
    public Resp<List<PaperDtoOut>> listTodoPaper(PaperDtoIn in) {
        Resp<List<PaperDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = PaperDao.listTodoPapersCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = PaperDao.listTodoPaper(BeanConvertUtil.beanCovertMap(in));
            List<PaperDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,PaperDtoOut.class);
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

}
