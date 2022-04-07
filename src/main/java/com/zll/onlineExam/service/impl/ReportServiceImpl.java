package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.pojo.out.ReportDtoOut;
import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.dao.ReportDao;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.in.ReportDtoIn;
import com.zll.onlineExam.service.ReportService;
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
public class ReportServiceImpl implements ReportService {
    private final ReportDao ReportDao;

    @Override
    public Resp<Void> addReport(ReportDtoIn in) {
        Resp<Void> resp = new Resp<>();

        ReportDao.addReport(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateReport(ReportDtoIn in) {
        Resp<Void> resp = new Resp<>();

        ReportDao.updateReport(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteReport(ReportDtoIn in) {
        Resp<Void> resp = new Resp<>();

        in.setStatus(ServiceConstant.STATUS_INVALID);

        ReportDao.updateReport(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<ReportDtoOut>> listReports(ReportDtoIn in) {
        Resp<List<ReportDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = ReportDao.listReportsCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = ReportDao.listReports(BeanConvertUtil.beanCovertMap(in));
            List<ReportDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,ReportDtoOut.class);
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
