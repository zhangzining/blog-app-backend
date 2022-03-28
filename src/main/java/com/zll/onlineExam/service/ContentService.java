package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.in.ContentDtoIn;
import com.zll.onlineExam.pojo.out.ContentDtoOut;

import java.util.List;

public interface ContentService {

    List<ContentDtoOut> searchContents(ContentDtoIn in);
    List<ContentDtoOut> recommendContents(ContentDtoIn in);
}
