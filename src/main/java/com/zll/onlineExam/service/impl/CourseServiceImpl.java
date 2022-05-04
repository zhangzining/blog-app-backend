package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.dao.CourseDao;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.in.CourseDtoOut;
import com.zll.onlineExam.pojo.out.CourseDtoIn;
import com.zll.onlineExam.service.CourseService;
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
public class CourseServiceImpl implements CourseService {
    private final CourseDao courseDao;

    @Override
    public Resp<Void> addCourse(CourseDtoIn in) {
        Resp<Void> resp = new Resp<>();

        courseDao.addCourse(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateCourse(CourseDtoIn in) {
        Resp<Void> resp = new Resp<>();

        courseDao.updateCourse(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteCourse(CourseDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setStatus(ServiceConstant.STATUS_INVALID);
        courseDao.updateCourse(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<CourseDtoOut>> listCourses(CourseDtoIn in) {
        Resp<List<CourseDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = courseDao.listCoursesCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = courseDao.listCourse(BeanConvertUtil.beanCovertMap(in));
            List<CourseDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,CourseDtoOut.class);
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