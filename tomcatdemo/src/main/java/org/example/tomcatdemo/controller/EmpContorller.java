package org.example.tomcatdemo.controller;

import org.example.tomcatdemo.pojo.Emp;
import org.example.tomcatdemo.pojo.Result;
import org.example.tomcatdemo.service.EmpService;
import org.example.tomcatdemo.service.impl.EmpServiceA;
import org.example.tomcatdemo.utils.XmlParserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class EmpContorller{
    @Autowired
    private EmpService empService;

    @RequestMapping("listEmp")
    public Result list(){
        //调用Service获取数据
        List<Emp> empList = empService.ListEmp();
        //3.响应数据
        return Result.success(empList);
    }
}
