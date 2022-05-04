package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.enums.MsgCode;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.in.HomeworkDtoIn;
import com.zll.onlineExam.pojo.in.QuestionDtoIn;
import com.zll.onlineExam.pojo.out.QuestionDtoOut;
import com.zll.onlineExam.service.QuestionService;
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
public class QuestionServiceImpl implements QuestionService {
    private final com.zll.onlineExam.dao.QuestionDao QuestionDao;

    @Override
    public Resp<Void> addQuestion(QuestionDtoIn in) {
        Resp<Void> resp = new Resp<>();

        QuestionDao.addQuestion(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> addQuestions(HomeworkDtoIn in) {
        Resp<Void> resp = new Resp<>();
        // 如果没传试卷数据报错
        if(in == null || in.getQuestions() == null || in.getQuestions().size() ==0){
            return new Resp<>(MsgCode.MSG_QUESTION_EMPTY);
        }

        QuestionDao.addQuestions(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateQuestion(QuestionDtoIn in) {
        Resp<Void> resp = new Resp<>();

        QuestionDao.updateQuestion(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteQuestion(QuestionDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setStatus(ServiceConstant.STATUS_INVALID);
        QuestionDao.updateQuestion(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<QuestionDtoOut>> listQuestions(QuestionDtoIn in) {
        Resp<List<QuestionDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = QuestionDao.listQuestionsCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = QuestionDao.listQuestion(BeanConvertUtil.beanCovertMap(in));
            List<QuestionDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,QuestionDtoOut.class);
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