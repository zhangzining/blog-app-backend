package com.zyw.zhuangdian.controller;

import com.alibaba.fastjson.JSONObject;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.QuestionDtoIn;
import com.zyw.zhuangdian.pojo.out.QuestionDtoOut;
import com.zyw.zhuangdian.service.QuestionService;
import com.zyw.zhuangdian.util.Assert;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import com.zyw.zhuangdian.util.RespUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/question")
@RequiredArgsConstructor
@Slf4j
public class QuestionController {
    private final QuestionService questionService;

    /**
     * 新增试卷
     * @param json
     * @return
     *//*
    @RequestMapping(value = "addQuestion",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> addQuestion(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"title","试卷标题不能为空");
        Assert.hasKeyAndValue(json,"type","试卷类型不能为空");
        Assert.hasKeyAndValue(json,"duration","试卷时长不能为空");
        Assert.hasKeyAndValue(json,"tag","试卷标签不能为空");
        Assert.hasKeyAndValue(json,"questions","题目不能为空");

        QuestionDtoIn in = BeanConvertUtil.covertBean(json, QuestionDtoIn.class);
        Resp<Void> resp = questionService.addQuestion(in);
        return RespUtil.OK(resp);
    }*/

    /**
     * 修改试卷基本信息
     * @param json
     * @return
     */
    @RequestMapping(value = "updateQuestion",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> updateQuestion(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"qid","主键ID不能为空");

        QuestionDtoIn in = BeanConvertUtil.covertBean(json, QuestionDtoIn.class);
        Resp<Void> resp = questionService.updateQuestion(in);
        return RespUtil.OK(resp);
    }

    /**
     * 删除试卷
     * @param json aid
     * @return
     */
    @RequestMapping(value = "deleteQuestion",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> deleteQuestion(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"qid","主键ID不能为空");

        QuestionDtoIn in = BeanConvertUtil.covertBean(json, QuestionDtoIn.class);
        Resp<Void> resp = questionService.deleteQuestion(in);
        return RespUtil.OK(resp);
    }

    /**
     * 列出试卷
     * @param json
     * @return
     *//*
    @RequestMapping(value = "listQuestion",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listQuestion(@RequestBody JSONObject json){

        QuestionDtoIn in = BeanConvertUtil.covertBean(json, QuestionDtoIn.class);
        Resp<List<QuestionDtoOut>> resp = questionService.listQuestions(in);
        return RespUtil.OK(resp);
    }*/
}
