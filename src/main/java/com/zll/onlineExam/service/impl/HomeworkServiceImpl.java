package com.zll.onlineExam.service.impl;


import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.dao.HomeworkDao;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.in.HomeworkDtoIn;
import com.zll.onlineExam.pojo.out.HomeworkDtoOut;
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
}