package com.zyw.zhuangdian.controller;

import com.alibaba.fastjson.JSONObject;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.ProductionDtoIn;
import com.zyw.zhuangdian.service.ProductionService;
import com.zyw.zhuangdian.util.Assert;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import com.zyw.zhuangdian.util.RespUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/production")
public class ProductionController {
    private final Logger logger = LoggerFactory.getLogger(FileController.class);

    @Autowired
    private ProductionService productionService;

    @RequestMapping(value = "addProduction",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> addProduction(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"base64File","文件内容不能为空");

        ProductionDtoIn in = BeanConvertUtil.covertBean(json, ProductionDtoIn.class);
        Resp<Void> resp = productionService.addProduction(in);
        return RespUtil.OK(resp);
    }
}
