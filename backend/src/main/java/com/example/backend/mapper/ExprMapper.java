package com.example.backend.mapper;

import com.example.backend.entity.Expr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ExprMapper {
    void insertBatch(List<Expr> exprList);

    void deleteByEmpIds(Integer[] ids);
}
