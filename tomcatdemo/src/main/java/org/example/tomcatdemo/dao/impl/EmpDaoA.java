package org.example.tomcatdemo.dao.impl;

import org.example.tomcatdemo.dao.EmpDap;
import org.example.tomcatdemo.pojo.Emp;
import org.example.tomcatdemo.utils.XmlParserUtils;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmpDaoA implements EmpDap {
    @Override
    public List<Emp> listEmp(){
        //1.加载并解析xml文件
        String file = this.getClass().getClassLoader().getResource("emp.xml").getFile();
        System.out.println(file);
        List<Emp> empList = XmlParserUtils.parse(file, Emp.class);
        return empList;
    }

}
