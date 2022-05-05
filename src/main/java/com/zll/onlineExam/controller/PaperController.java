package com.zll.onlineExam.controller;

import com.alibaba.fastjson.JSONObject;
import com.zll.onlineExam.enums.MsgCode;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.PaperDtoIn;
import com.zll.onlineExam.pojo.out.PaperDtoOut;
import com.zll.onlineExam.service.PaperService;
import com.zll.onlineExam.service.QuestionService;
import com.zll.onlineExam.util.Assert;
import com.zll.onlineExam.util.BeanConvertUtil;
import com.zll.onlineExam.util.RespUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/paper")
@RequiredArgsConstructor
@Slf4j
public class PaperController {
    private final PaperService paperService;
    private final QuestionService questionService;

    /**
     * 新增试卷
     * @param json
     * @return
     */
    @RequestMapping(value = "addPaper",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> addPaper(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"title","作业标题不能为空");
        Assert.hasKeyAndValue(json,"questions","题目不能为空");
//        Assert.hasKeyAndValue(json,"uid","用户ID不能为空");

        PaperDtoIn in = BeanConvertUtil.covertBean(json, PaperDtoIn.class);
        if (in.getQuestions() == null || in.getQuestions().size() == 0){
            return RespUtil.SYSTEM_ERROR(MsgCode.MSG_QUESTION_EMPTY);
        }
        // 插入试卷信息
        paperService.addPaper(in);
        Resp<List<PaperDtoOut>> papers = paperService.listPapers(in);
        if (papers.getData() == null || papers.getData().size() == 0){
            // 如果插入失败，返回错误
            return RespUtil.SYSTEM_ERROR(MsgCode.MSG_DAO_ERROR);
        }


        in.setPid(papers.getData().get(0).getPid());
        // 插入题目信息
        Resp<Void> resp = questionService.addQuestions(in);
        return RespUtil.OK(resp);
    }

    /**
     * 修改试卷基本信息
     * @param json
     * @return
     */
    @RequestMapping(value = "updatePaper",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> updatePaper(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"pid","主键ID不能为空");

        PaperDtoIn in = BeanConvertUtil.covertBean(json, PaperDtoIn.class);
        Resp<Void> resp = paperService.updatePaper(in);
        return RespUtil.OK(resp);
    }

    /**
     * 删除试卷
     * @param json aid
     * @return
     */
    @RequestMapping(value = "deletePaper",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> deletePaper(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"pid","主键ID不能为空");

        PaperDtoIn in = BeanConvertUtil.covertBean(json, PaperDtoIn.class);
        Resp<Void> resp = paperService.deletePaper(in);
        return RespUtil.OK(resp);
    }

    /**
     * 列出试卷
     * @param json
     * @return
     */
    @RequestMapping(value = "listPaper",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listPaper(@RequestBody JSONObject json){
        PaperDtoIn in = BeanConvertUtil.covertBean(json, PaperDtoIn.class);
        Resp<List<PaperDtoOut>> resp = paperService.listPapers(in);
        return RespUtil.OK(resp);
    }

    /**
     * 列出未做的试卷
     * @param json
     * @return
     */
    @RequestMapping(value = "listTodoPaper",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listTodoPaper(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"uid","uID不能为空");

        PaperDtoIn in = BeanConvertUtil.covertBean(json, PaperDtoIn.class);
        Resp<List<PaperDtoOut>> resp = paperService.listTodoPaper(in);
        return RespUtil.OK(resp);
    }

    /**
     * 列出已做的试卷
     * @param json
     * @return
     */
    @RequestMapping(value = "listDonePaper",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listDonePaper(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"uid","uID不能为空");

        PaperDtoIn in = BeanConvertUtil.covertBean(json, PaperDtoIn.class);
        Resp<List<PaperDtoOut>> resp = paperService.listDonePaper(in);
        return RespUtil.OK(resp);
    }

    /**
     * 列出试卷题目
     * @param json
     * @return
     */
    @RequestMapping(value = "listPaperQuestion",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listPaperQuestion(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"pid","主键ID不能为空");
//        Assert.hasKeyAndValue(json,"uid","用户ID不能为空");

        PaperDtoIn in = BeanConvertUtil.covertBean(json, PaperDtoIn.class);
        Resp<PaperDtoOut> resp = paperService.listPaperQuestions(in);
        return RespUtil.OK(resp);
    }

}
