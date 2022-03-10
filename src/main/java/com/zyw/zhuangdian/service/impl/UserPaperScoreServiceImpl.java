package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.constant.ServiceConstant;
import com.zyw.zhuangdian.dao.UserPaperScoreDao;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.PageDto;
import com.zyw.zhuangdian.pojo.in.UserPaperScoreDtoIn;
import com.zyw.zhuangdian.pojo.out.UserPaperScoreDtoOut;
import com.zyw.zhuangdian.service.UserPaperScoreService;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserPaperScoreServiceImpl implements UserPaperScoreService {
    private final UserPaperScoreDao UserPaperScoreDao;

    @Override
    public Resp<Void> addUserPaperScore(UserPaperScoreDtoIn in) {
        Resp<Void> resp = new Resp<>();

        UserPaperScoreDao.addUserPaperScore(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateUserPaperScore(UserPaperScoreDtoIn in) {
        Resp<Void> resp = new Resp<>();

        UserPaperScoreDao.updateUserPaperScore(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteUserPaperScore(UserPaperScoreDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setStatus(ServiceConstant.STATUS_INVALID);
        UserPaperScoreDao.updateUserPaperScore(BeanConvertUtil.beanCovertMap(in));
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
        int count = UserPaperScoreDao.listUserPaperScoresCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = UserPaperScoreDao.listUserPaperScore(BeanConvertUtil.beanCovertMap(in));
            List<UserPaperScoreDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,UserPaperScoreDtoOut.class);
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