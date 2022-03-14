package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.constant.ServiceConstant;
import com.zyw.zhuangdian.dao.UserQuestionAnswerDao;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.PageDto;
import com.zyw.zhuangdian.pojo.in.PaperDtoIn;
import com.zyw.zhuangdian.pojo.in.UserQuestionAnswerDtoIn;
import com.zyw.zhuangdian.pojo.out.UserQuestionAnswerDtoOut;
import com.zyw.zhuangdian.service.UserQuestionAnswerService;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserQuestionAnswerServiceImpl implements UserQuestionAnswerService {
    private final UserQuestionAnswerDao UserQuestionAnswerDao;

    @Override
    public Resp<Void> addUserQuestionAnswer(UserQuestionAnswerDtoIn in) {
        Resp<Void> resp = new Resp<>();

        UserQuestionAnswerDao.addUserQuestionAnswer(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }
    @Override
    public Resp<Void> addUserQuestionAnswers(PaperDtoIn in) {
        Resp<Void> resp = new Resp<>();

        UserQuestionAnswerDao.addUserQuestionAnswers(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateUserQuestionAnswer(UserQuestionAnswerDtoIn in) {
        Resp<Void> resp = new Resp<>();

        UserQuestionAnswerDao.updateUserQuestionAnswer(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteUserQuestionAnswer(UserQuestionAnswerDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setStatus(ServiceConstant.STATUS_INVALID);
        UserQuestionAnswerDao.updateUserQuestionAnswer(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<UserQuestionAnswerDtoOut>> listUserQuestionAnswers(UserQuestionAnswerDtoIn in) {
        Resp<List<UserQuestionAnswerDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = UserQuestionAnswerDao.listUserQuestionAnswersCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = UserQuestionAnswerDao.listUserQuestionAnswer(BeanConvertUtil.beanCovertMap(in));
            List<UserQuestionAnswerDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles, UserQuestionAnswerDtoOut.class);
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