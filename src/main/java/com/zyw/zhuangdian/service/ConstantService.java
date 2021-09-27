package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.ConstantDtoIn;
import com.zyw.zhuangdian.pojo.out.ConstantDtoOut;

import java.util.List;

public interface ConstantService {
    Resp<Void> addConstant(ConstantDtoIn in);
    Resp<Void> updateConstant(ConstantDtoIn in);
    Resp<Void> deleteConstant(ConstantDtoIn in);
    Resp<List<ConstantDtoOut>> listConstants(ConstantDtoIn in);
}
