package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.CommentDtoIn;
import com.zll.onlineExam.pojo.out.CommentDtoOut;

import java.util.List;

public interface CommentService {
    Resp<Void> addComment(CommentDtoIn in);
    Resp<Void> updateComment(CommentDtoIn in);
    Resp<Void> deleteComment(CommentDtoIn in);
    Resp<List<CommentDtoOut>> listComments(CommentDtoIn in);
}
