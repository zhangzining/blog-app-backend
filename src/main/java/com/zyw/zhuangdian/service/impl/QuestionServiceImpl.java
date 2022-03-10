package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.constant.ServiceConstant;
import com.zyw.zhuangdian.dao.QuestionDao;
import com.zyw.zhuangdian.enums.MsgCode;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.PageDto;
import com.zyw.zhuangdian.pojo.in.PaperDtoIn;
import com.zyw.zhuangdian.pojo.in.QuestionDtoIn;
import com.zyw.zhuangdian.pojo.out.QuestionDtoOut;
import com.zyw.zhuangdian.service.QuestionService;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import com.zyw.zhuangdian.util.RespUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionServiceImpl implements QuestionService {
    private final QuestionDao QuestionDao;

    @Override
    public Resp<Void> addQuestion(QuestionDtoIn in) {
        Resp<Void> resp = new Resp<>();

        QuestionDao.addQuestion(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> addQuestions(PaperDtoIn in) {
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