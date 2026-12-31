package com.Ibaad.Expensetracker.repository;

import DTO.CurrencycodeANDIncomeDTO;
import com.Ibaad.Expensetracker.model.Income_entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Date;
//import java.time.LocalDate;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface IncomeRepository extends JpaRepository<Income_entity,Integer> {
    @Query("Select new DTO.CurrencycodeANDIncomeDTO$CurrencyAndIncome(i.Income, i.Currency) " +
            "From Income_entity i " +
            "Where i.personalinfo.UserID = :UserID " +
            "And i.SalaryReciveDate between :DATE1 And :DATE2")
    List<CurrencycodeANDIncomeDTO.CurrencyAndIncome> getIncome (@Param("DATE1") LocalDate DATE1, @Param("DATE2") LocalDate DATE2, @Param("UserID") int UserID);

}
