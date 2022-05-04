package com.zll.onlineExam.controller;

import com.alibaba.fastjson.JSONObject;
import com.zll.onlineExam.enums.MsgCode;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.HomeworkDtoIn;
import com.zll.onlineExam.pojo.out.HomeworkDtoOut;
import com.zll.onlineExam.service.HomeworkService;
import com.zll.onlineExam.service.QuestionService;
import com.zll.onlineExam.util.Assert;
import com.zll.onlineExam.util.BeanConvertUtil;
import com.zll.onlineExam.util.RespUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/homework")
@RequiredArgsConstructor
@Slf4j
public class HomeworkController {
    private final HomeworkService homeworkService;
    private final QuestionService questionService;

    /**
     * 新增作业
     * @param json
     * @return
     */
    @RequestMapping(value = "addHomework",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> addHomework(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"title","作业标题不能为空");
        Assert.hasKeyAndValue(json,"uid","用户ID不能为空");

        HomeworkDtoIn in = BeanConvertUtil.covertBean(json, HomeworkDtoIn.class);
        if (in.getQuestions() == null || in.getQuestions().size() == 0){
            return RespUtil.SYSTEM_ERROR(MsgCode.MSG_QUESTION_EMPTY);
        }
        // 插入作业信息
        homeworkService.addHomework(in);
        Resp<List<HomeworkDtoOut>> homeworks = homeworkService.listHomeworks(in);
        if (homeworks.getData() == null || homeworks.getData().size() == 0){
            // 如果插入失败，返回错误
            return RespUtil.SYSTEM_ERROR(MsgCode.MSG_DAO_ERROR);
        }


        in.setId(homeworks.getData().get(0).getId());
        // 插入题目信息
        Resp<Void> resp = questionService.addQuestions(in);
        return RespUtil.OK(resp);
    }

    /**
     * 修改作业基本信息
     * @param json
     * @return
     */
    @RequestMapping(value = "updateHomework",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> updateHomework(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"id","主键ID不能为空");

        HomeworkDtoIn in = BeanConvertUtil.covertBean(json, HomeworkDtoIn.class);
        Resp<Void> resp = homeworkService.updateHomework(in);
        return RespUtil.OK(resp);
    }

    /**
     * 删除作业
     * @param json aid
     * @return
     */
    @RequestMapping(value = "deleteHomework",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> deleteHomework(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"id","主键ID不能为空");

        HomeworkDtoIn in = BeanConvertUtil.covertBean(json, HomeworkDtoIn.class);
        Resp<Void> resp = homeworkService.deleteHomework(in);
        return RespUtil.OK(resp);
    }

    /**
     * 列出作业
     * @param json
     * @return
     */
    @RequestMapping(value = "listHomework",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listHomework(@RequestBody JSONObject json){

        HomeworkDtoIn in = BeanConvertUtil.covertBean(json, HomeworkDtoIn.class);
        Resp<List<HomeworkDtoOut>> resp = homeworkService.listHomeworks(in);
        return RespUtil.OK(resp);
    }

    /**
     * 列出作业题目
     * @param json
     * @return
     */
    @RequestMapping(value = "listHomeworkQuestion",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listHomeworkQuestion(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"id","主键ID不能为空");
//        Assert.hasKeyAndValue(json,"uid","用户ID不能为空");

        HomeworkDtoIn in = BeanConvertUtil.covertBean(json, HomeworkDtoIn.class);
        Resp<HomeworkDtoOut> resp = homeworkService.listHomeworkQuestions(in);
        return RespUtil.OK(resp);
    }

   }
