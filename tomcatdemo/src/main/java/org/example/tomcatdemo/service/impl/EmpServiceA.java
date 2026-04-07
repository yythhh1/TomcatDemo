package org.example.tomcatdemo.service.impl;

import org.example.tomcatdemo.dao.EmpDap;
import org.example.tomcatdemo.dao.impl.EmpDaoA;
import org.example.tomcatdemo.pojo.Emp;
import org.example.tomcatdemo.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component //这个注解表明将该类交给IOC容器管理,成为IOC容器中的Bean
public class EmpServiceA implements EmpService {
    @Autowired//这个注解表明运行时IOC容器会提供该类型的bean遍历，并赋值给该变量-依赖注入
    private EmpDap empdap;
    @Override
    public List<Emp> ListEmp(){
        //1,调用数据
        List<Emp> empList = empdap.listEmp();
        //2.对数据进行转换处理
        for(Emp emp : empList){
            //2.1处理男女
            String gender = emp.getGender();
            if("1".equals(gender)){
                emp.setGender("男");
            }else if("2".equals(gender)){
                emp.setGender("女");
            }
            //2.2处理job
            String job = emp.getJob();
            if("1".equals(job)){
                emp.setJob("讲师");
            }else if("2".equals(job)){
                emp.setJob("班主任");
            }else if("3".equals(job)){
                emp.setJob("就业指导");
            }
        }
        return empList;
    }
}
