package com.zll.onlineExam.controller;

import com.alibaba.fastjson.JSONObject;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.CourseDtoOut;
import com.zll.onlineExam.pojo.out.CourseDtoIn;
import com.zll.onlineExam.service.CourseService;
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
@RequestMapping("/course")
@RequiredArgsConstructor
@Slf4j
public class CourseController {
    private final CourseService courseService;

    /**
     * 新增课表
     * @param json
     * @return
     */
    @RequestMapping(value = "addCourse",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> addCourse(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"creator","创建者ID不能为空");
        Assert.hasKeyAndValue(json,"courseName","课程名称不能为空");
        Assert.hasKeyAndValue(json,"courseDay","课程日不能为空");
        Assert.hasKeyAndValue(json,"startSection","课程开始节数不能为空");
        Assert.hasKeyAndValue(json,"endSection","课程结束节数不能为空");

        CourseDtoIn in = BeanConvertUtil.covertBean(json, CourseDtoIn.class);
        Resp<Void> resp = courseService.addCourse(in);
        return RespUtil.OK(resp);
    }

    /**
     * 修改课表基本信息
     * @param json
     * @return
     */
    @RequestMapping(value = "updateCourse",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> updateCourse(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"id","主键ID不能为空");

        CourseDtoIn in = BeanConvertUtil.covertBean(json, CourseDtoIn.class);
        Resp<Void> resp = courseService.updateCourse(in);
        return RespUtil.OK(resp);
    }

    /**
     * 删除课表
     * @param json id
     * @return
     */
    @RequestMapping(value = "deleteCourse",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> deleteCourse(@RequestBody JSONObject json){
        Assert.hasKeyAndValue(json,"id","主键ID不能为空");

        CourseDtoIn in = BeanConvertUtil.covertBean(json, CourseDtoIn.class);
        Resp<Void> resp = courseService.deleteCourse(in);
        return RespUtil.OK(resp);
    }

    /**
     * 列出课表
     * @param json
     * @return
     */
    @RequestMapping(value = "listCourse",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listCourse(@RequestBody JSONObject json){

        CourseDtoIn in = BeanConvertUtil.covertBean(json, CourseDtoIn.class);
        Resp<List<CourseDtoOut>> resp = courseService.listCourses(in);
        return RespUtil.OK(resp);
    }
}
