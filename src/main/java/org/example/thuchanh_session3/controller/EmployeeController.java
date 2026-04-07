package org.example.thuchanh_session3.controller;


import org.example.thuchanh_session3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employees")
    public String getEmployees(Model model){
        List<Employee> list = new ArrayList<>();

        list.add(new Employee(1, "Nguyen Van A", "IT", 10000));
        list.add(new Employee(2, "Le Van B", "Kinh doanh", 5000));
        list.add(new Employee(3, "Nguyen Thi C", "Thiết kế", 15000));
        list.add(new Employee(4, "Nguyen Thi D", "Báo chí", 9000));
        list.add(new Employee(5, "Tran Van E", "Truyen thong", 20000));

        model.addAttribute("employees", list);
        return "employee-list";
    }
}
