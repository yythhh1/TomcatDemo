package org.example.tomcatdemo.dao;

import org.example.tomcatdemo.pojo.Emp;

import java.util.List;

public interface EmpDap {
    //获取员工列表数据
    public List<Emp> listEmp();
}
