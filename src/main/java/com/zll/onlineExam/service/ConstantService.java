package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.in.ConstantDtoIn;
import com.zll.onlineExam.pojo.out.ConstantDtoOut;
import com.zll.onlineExam.pojo.Resp;

import java.util.List;

public interface ConstantService {
    Resp<Void> addConstant(ConstantDtoIn in);
    Resp<Void> updateConstant(ConstantDtoIn in);
    Resp<Void> deleteConstant(ConstantDtoIn in);
    Resp<List<ConstantDtoOut>> listConstants(ConstantDtoIn in);
}
