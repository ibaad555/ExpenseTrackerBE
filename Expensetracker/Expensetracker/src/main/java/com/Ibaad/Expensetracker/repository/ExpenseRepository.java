package com.Ibaad.Expensetracker.repository;

import DTO.CurrencycodeANDIncomeDTO;
import DTO.ExpenseCurrencyAndAmount;
import com.Ibaad.Expensetracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense,Integer> {
    @Query("Select new DTO.ExpenseCurrencyAndAmount$displayCodeAndAmount(i.amount, i.Currency) " +
            "From Expense i " +
            "Where i.personalinfo.UserID = :UserID " +
            "And i.ParchesDate between :fromDate And :ToDate")
    List<ExpenseCurrencyAndAmount.displayCodeAndAmount> getTotalAmountOfExpense(@Param("UserID") int UserID, @Param("fromDate")LocalDate Datefrom , @Param("ToDate") LocalDate ToCurrentDate);

    @Query("Select everyThing From Expense everyThing where everyThing.personalinfo.UserID = :UserID And everyThing.ParchesDate = :today" )
    List<Expense> getEverything(@Param("UserID") int UserID, @Param("today") LocalDate today);


    @Query("Select new DTO.ExpenseCurrencyAndAmount$getExpenseForSummary(i.expense_desc, i.Marchant,i.amount,i.Currency,i.ExpenseType,i.ParchesDate) " +
            "From Expense i " +
            "Where i.personalinfo.UserID = :UserID " +
            "And i.ParchesDate between :FromDate And :today")
    List<ExpenseCurrencyAndAmount.getExpenseForSummary> getExpense(@Param("UserID") int UserID, @Param("FromDate")LocalDate FromDate ,@Param("today") LocalDate today);
}
