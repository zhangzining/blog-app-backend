package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.constant.ServiceConstant;
import com.zyw.zhuangdian.dao.ReportDao;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.PageDto;
import com.zyw.zhuangdian.pojo.in.ReportDtoIn;
import com.zyw.zhuangdian.pojo.out.ReportDtoOut;
import com.zyw.zhuangdian.service.ReportService;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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
