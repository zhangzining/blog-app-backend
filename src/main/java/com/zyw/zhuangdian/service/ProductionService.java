package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.ProductionDtoIn;
import com.zyw.zhuangdian.pojo.out.ProductionDtoOut;

import java.util.List;

public interface ProductionService {
    Resp<Void> addProduction(ProductionDtoIn in);
    Resp<Void> updateProduction(ProductionDtoIn in);
    Resp<Void> deleteProduction(ProductionDtoIn in);
    Resp<List<ProductionDtoOut>> listProductions(ProductionDtoIn in);
    Resp<List<ProductionDtoOut>> listUserProduction(ProductionDtoIn in);
    Resp<Void> exchangeProduction(ProductionDtoIn in);
}
