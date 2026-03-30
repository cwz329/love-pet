package com.project.demo.controller;

import com.project.demo.entity.AppointmentInspection;
import com.project.demo.service.AppointmentInspectionService;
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
 * 预约检查：(AppointmentInspection)表控制层
 *
 */
@RestController
@RequestMapping("/appointment_inspection")
public class AppointmentInspectionController extends BaseController<AppointmentInspection, AppointmentInspectionService> {

    /**
     * 预约检查对象
     */
    @Autowired
    public AppointmentInspectionController(AppointmentInspectionService service) {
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
