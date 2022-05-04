package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.dao.NoteDao;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.in.NoteDtoIn;
import com.zll.onlineExam.pojo.out.NoteDtoOut;
import com.zll.onlineExam.service.NoteService;
import com.zll.onlineExam.util.BeanConvertUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class NoteServiceImpl implements NoteService {
    private final NoteDao noteDao;

    @Override
    public Resp<Void> addNote(NoteDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setUpdateTime(new Date());

        noteDao.addNote(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateNote(NoteDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setUpdateTime(new Date());

        noteDao.updateNote(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteNote(NoteDtoIn in) {
        Resp<Void> resp = new Resp<>();
        in.setStatus(ServiceConstant.STATUS_INVALID);
        noteDao.updateNote(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<NoteDtoOut>> listNotes(NoteDtoIn in) {
        Resp<List<NoteDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = noteDao.listNotesCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = noteDao.listNote(BeanConvertUtil.beanCovertMap(in));
            List<NoteDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(articles,NoteDtoOut.class);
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