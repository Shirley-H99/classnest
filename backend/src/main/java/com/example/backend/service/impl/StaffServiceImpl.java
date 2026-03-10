package com.example.backend.service.impl;

import com.example.backend.entity.Expr;
import com.example.backend.entity.PageResult;
import com.example.backend.entity.Staff;
import com.example.backend.mapper.ExprMapper;
import com.example.backend.mapper.StaffMapper;
import com.example.backend.service.StaffService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
public class StaffServiceImpl implements StaffService {
    @Autowired
    private StaffMapper staffMapper;

    @Autowired
    private ExprMapper exprMapper;

    // this is for manual version of getting pages
//    public PageResult<Staff> getPage(int page, int pageSize) {
//        Long total_num = staffMapper.getAmount();
//
//        int start = (page - 1) * pageSize;
//        PageResult<Staff> ans = new PageResult<>(total_num, staffMapper.list(start, pageSize));
//        return ans;
//    }

    public PageResult<Staff> getPage(int page, int pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
        PageHelper.startPage(page, pageSize);
        List<Staff> list = staffMapper.list(name, gender, begin, end);
        //this is from pagehelper, include all the results from the pagehelper
        Page<Staff> pages = (Page<Staff>) list;
        return new PageResult<>(pages.getTotal(), pages.getResult());
    }

    @Transactional
    public void add(Staff staff) {
        staff.setCreateTime(LocalDateTime.now());
        staff.setUpdateTime(LocalDateTime.now());
        staffMapper.add(staff);

        int id = staff.getId();
        int x = 1 / 0;
        List<Expr> exprList = staff.getExprList();
        if (exprList != null && exprList.size() > 0) {
            exprList.forEach(expr -> {expr.setEmpId(id);});
            exprMapper.insertBatch(exprList);
        }
    }


    public void deleteByIds(Integer[] ids) {
        staffMapper.deleteByIds(ids);

        exprMapper.deleteByEmpIds(ids);
    }

    public Staff getById(Integer id){
        return staffMapper.findById(id);
    }

    public void update(Staff staff) {
        staff.setUpdateTime(LocalDateTime.now());
        staffMapper.update(staff);

        //first delete all of the experience
        int id = staff.getId();
        exprMapper.deleteByEmpIds(new Integer[]{id});

        List<Expr> exprList = staff.getExprList();
        if (exprList != null && exprList.size() > 0) {
            exprList.forEach(expr -> {expr.setEmpId(id);});
            exprMapper.insertBatch(exprList);
        }

    }
}
