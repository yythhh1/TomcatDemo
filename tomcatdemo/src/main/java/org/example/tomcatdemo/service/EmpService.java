package org.example.tomcatdemo.service;

import org.example.tomcatdemo.pojo.Emp;

import java.util.List;

public interface EmpService {
    //获取员工列表
    public List<Emp> ListEmp();
}
