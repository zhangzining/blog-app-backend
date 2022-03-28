package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.out.ProductionDtoOut;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.ProductionDtoIn;

import java.util.List;

public interface ProductionService {
    Resp<Void> addProduction(ProductionDtoIn in);
    Resp<Void> updateProduction(ProductionDtoIn in);
    Resp<Void> deleteProduction(ProductionDtoIn in);
    Resp<List<ProductionDtoOut>> listProductions(ProductionDtoIn in);
    Resp<List<ProductionDtoOut>> listUserProduction(ProductionDtoIn in);
    Resp<Void> exchangeProduction(ProductionDtoIn in);
}
