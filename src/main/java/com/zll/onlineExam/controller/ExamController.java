package com.zll.onlineExam.controller;

import com.alibaba.fastjson.JSONObject;
import com.zll.onlineExam.enums.MsgCode;
import com.zll.onlineExam.util.Assert;
import com.zll.onlineExam.util.BeanConvertUtil;
import com.zll.onlineExam.util.RespUtil;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.HomeworkDtoIn;
import com.zll.onlineExam.pojo.in.UserQuestionAnswerDtoIn;
import com.zll.onlineExam.service.UserPaperScoreService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/exam")
@RequiredArgsConstructor
@Slf4j
public class ExamController {
    private final UserPaperScoreService userPaperScoreService;

    /**
     * 提交考试结果
     * @param json
     * @return
     */
    @RequestMapping(value = "commitExam",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> addPaper(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"pid","试卷标题不能为空");
        Assert.hasKeyAndValue(json,"userAnswers","用户答案不能为空");
        Assert.hasKeyAndValue(json,"uid","用户ID不能为空");
        Assert.hasKeyAndValue(json,"costTime","做题时长不能为空");

        HomeworkDtoIn in = BeanConvertUtil.covertBean(json, HomeworkDtoIn.class);
        in.setUserAnswers(BeanConvertUtil.covertBeanList(json.getJSONArray("userAnswers"), UserQuestionAnswerDtoIn.class));
        if (in.getUserAnswers() == null || in.getUserAnswers().size() == 0){
            return RespUtil.SYSTEM_ERROR(MsgCode.MSG_ANSWER_EMPTY);
        }
        // 计算成绩 并 插入记录
        Resp<Void> resp = userPaperScoreService.computeScore(in);

        return RespUtil.OK(resp);
    }

}
