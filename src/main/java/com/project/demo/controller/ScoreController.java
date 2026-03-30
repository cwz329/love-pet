package com.project.demo.controller;

import com.project.demo.entity.Score;
import com.project.demo.service.ScoreService;

import com.project.demo.controller.base.BaseController;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

/**
 * 评分：(Score)表控制层
 *
 */
@RestController
@RequestMapping("score")
public class ScoreController extends BaseController<Score, ScoreService> {
    /**
     * 服务对象
     */
    @Autowired
    public ScoreController(ScoreService service) {
        setService(service);
    }

}


