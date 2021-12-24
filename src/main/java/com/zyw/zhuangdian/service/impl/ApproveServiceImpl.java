package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.dao.ApproveDao;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.PageDto;
import com.zyw.zhuangdian.pojo.in.ApproveDtoIn;
import com.zyw.zhuangdian.pojo.out.ApproveDtoOut;
import com.zyw.zhuangdian.service.ApproveService;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ApproveServiceImpl implements ApproveService {
    private final ApproveDao ApproveDao;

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
