package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.pojo.dto.HistoryDto;
import com.zll.onlineExam.service.HistoryService;
import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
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
public class HistoryServiceImpl implements HistoryService {
    private final com.zll.onlineExam.dao.HistoryDao HistoryDao;

    @Override
    public Resp<Void> addHistory(HistoryDto in) {
        Resp<Void> resp = new Resp<>();

        HistoryDao.addHistory(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateHistory(HistoryDto in) {
        Resp<Void> resp = new Resp<>();

        HistoryDao.updateHistory(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteHistory(HistoryDto in) {
        Resp<Void> resp = new Resp<>();
        in.setStatus(ServiceConstant.STATUS_INVALID);
        HistoryDao.updateHistory(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<HistoryDto>> listHistories(HistoryDto in) {
        Resp<List<HistoryDto>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = HistoryDao.listHistoriesCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = HistoryDao.listHistory(BeanConvertUtil.beanCovertMap(in));
            List<HistoryDto> dtoOuts = BeanConvertUtil.covertBeanList(articles,HistoryDto.class);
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
