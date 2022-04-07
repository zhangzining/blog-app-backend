package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.pojo.in.ApproveDtoIn;
import com.zll.onlineExam.pojo.out.ApproveDtoOut;
import com.zll.onlineExam.service.ApproveService;
import com.zll.onlineExam.util.BeanConvertUtil;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ApproveServiceImpl implements ApproveService {
    private final com.zll.onlineExam.dao.ApproveDao ApproveDao;

    @Override
    public Resp<Void> addApprove(ApproveDtoIn in) {
        Resp<Void> resp = new Resp<>();

        ApproveDao.addApprove(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateApprove(ApproveDtoIn in) {
        Resp<Void> resp = new Resp<>();

        ApproveDao.updateApprove(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteApprove(ApproveDtoIn in) {
        Resp<Void> resp = new Resp<>();
        ApproveDao.deleteApprove(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<ApproveDtoOut>> listApproves(ApproveDtoIn in) {
        Resp<List<ApproveDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        // 手动装配
        int count = ApproveDao.listApprovesCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = ApproveDao.listApproves(BeanConvertUtil.beanCovertMap(in));
            List<ApproveDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,ApproveDtoOut.class);
//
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
