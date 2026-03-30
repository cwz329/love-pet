package com.project.demo.controller;

import com.project.demo.entity.RescueSite;
import com.project.demo.service.RescueSiteService;
import com.project.demo.controller.base.BaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;


/**
 * 救助站点：(RescueSite)表控制层
 *
 */
@RestController
@RequestMapping("/rescue_site")
public class RescueSiteController extends BaseController<RescueSite, RescueSiteService> {

    /**
     * 救助站点对象
     */
    @Autowired
    public RescueSiteController(RescueSiteService service) {
        setService(service);
    }



    @PostMapping("/add")
    @Transactional
    public Map<String, Object> add(HttpServletRequest request) throws IOException {
        Map<String,Object> paramMap = service.readBody(request.getReader());
        this.addMap(paramMap);
        return success(1);
    }


}
