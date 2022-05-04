package com.zll.onlineExam.controller;

import com.alibaba.fastjson.JSONObject;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.NoteDtoIn;
import com.zll.onlineExam.pojo.out.NoteDtoOut;
import com.zll.onlineExam.service.NoteService;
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
@RequestMapping("/note")
@RequiredArgsConstructor
@Slf4j
public class NoteController {
    private final NoteService noteService;

    /**
     * 新增笔记
     * @param json
     * @return
     */
    @RequestMapping(value = "addNote",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> addNote(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"creator","创建者ID不能为空");
        Assert.hasKeyAndValue(json,"title","标题不能为空");
        Assert.hasKeyAndValue(json,"content","内容不能为空");
        Assert.hasKeyAndValue(json,"importance","重要度不能为空");

        NoteDtoIn in = BeanConvertUtil.covertBean(json, NoteDtoIn.class);
        Resp<Void> resp = noteService.addNote(in);
        return RespUtil.OK(resp);
    }

    /**
     * 修改笔记基本信息
     * @param json
     * @return
     */
    @RequestMapping(value = "updateNote",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> updateNote(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"id","主键ID不能为空");

        NoteDtoIn in = BeanConvertUtil.covertBean(json, NoteDtoIn.class);
        Resp<Void> resp = noteService.updateNote(in);
        return RespUtil.OK(resp);
    }

    /**
     * 删除笔记
     * @param json id
     * @return
     */
    @RequestMapping(value = "deleteNote",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> deleteNote(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"id","主键ID不能为空");

        NoteDtoIn in = BeanConvertUtil.covertBean(json, NoteDtoIn.class);
        Resp<Void> resp = noteService.deleteNote(in);
        return RespUtil.OK(resp);
    }

    /**
     * 列出笔记
     * @param json
     * @return
     */
    @RequestMapping(value = "listNote",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listNote(@RequestBody JSONObject json){

        NoteDtoIn in = BeanConvertUtil.covertBean(json, NoteDtoIn.class);
        Resp<List<NoteDtoOut>> resp = noteService.listNotes(in);
        return RespUtil.OK(resp);
    }
}
