package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.dao.ApproveDao;
import com.zll.onlineExam.dao.CommentDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.dto.UserDto;
import com.zll.onlineExam.pojo.in.ApproveDtoIn;
import com.zll.onlineExam.pojo.in.CommentDtoIn;
import com.zll.onlineExam.pojo.out.CommentDtoOut;
import com.zll.onlineExam.service.CommentService;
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
public class CommentServiceImpl implements CommentService {
    private final CommentDao CommentDao;
    private final ApproveDao approveDao;

    @Override
    public Resp<Void> addComment(CommentDtoIn in) {
        Resp<Void> resp = new Resp<>();

        CommentDao.addComment(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateComment(CommentDtoIn in) {
        Resp<Void> resp = new Resp<>();

        CommentDao.updateComment(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteComment(CommentDtoIn in) {
        Resp<Void> resp = new Resp<>();

        in.setStatus(ServiceConstant.STATUS_INVALID);

        CommentDao.updateComment(BeanConvertUtil.beanCovertMap(in));
//        级联删除点赞记录
        ApproveDtoIn approveDtoIn = new ApproveDtoIn();
        approveDtoIn.setToAid(in.getCid());
        approveDtoIn.setType("comment");
        try{
            approveDao.deleteApprove(BeanConvertUtil.beanCovertMap(approveDtoIn));
        }catch(MyDaoException e){
            log.info("没有点赞记录");
        }
        return resp;
    }

    @Override
    public Resp<List<CommentDtoOut>> listComments(CommentDtoIn in) {
        Resp<List<CommentDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = CommentDao.listCommentsCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> comments = CommentDao.listComments(BeanConvertUtil.beanCovertMap(in));
            List<CommentDtoOut> dtoOuts = new ArrayList<>();
            for (Map out:comments){
                CommentDtoOut o = BeanConvertUtil.covertBean(out,CommentDtoOut.class);
                UserDto u = BeanConvertUtil.covertBean(out,UserDto.class);
                u.harmless();
                o.setUser(u);
                dtoOuts.add(o);
            }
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
