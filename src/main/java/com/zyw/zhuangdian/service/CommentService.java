package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.CommentDtoIn;
import com.zyw.zhuangdian.pojo.out.CommentDtoOut;

import java.util.List;

public interface CommentService {
    Resp<Void> addComment(CommentDtoIn in);
    Resp<Void> updateComment(CommentDtoIn in);
    Resp<Void> deleteComment(CommentDtoIn in);
    Resp<List<CommentDtoOut>> listComments(CommentDtoIn in);
}
