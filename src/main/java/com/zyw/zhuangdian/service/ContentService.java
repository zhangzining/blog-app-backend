package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.in.ContentDtoIn;
import com.zyw.zhuangdian.pojo.out.ContentDtoOut;

import java.util.List;

public interface ContentService {

    List<ContentDtoOut> searchContents(ContentDtoIn in);
    List<ContentDtoOut> recommendContents(ContentDtoIn in);
}
