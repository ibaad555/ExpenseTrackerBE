package com.Ibaad.Expensetracker.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.sql.Date;
import java.time.LocalDate;

@Entity
@Table(name = "expense")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ExpenseID;

    public String getExpense_desc() {
        return expense_desc;
    }

    public void setExpense_desc(String expense_desc) {
        this.expense_desc = expense_desc;
    }

    // private int UserID;
   @JsonProperty("expense_desc")
    private String expense_desc;
    private String ExpenseType;
    private float amount;
    private String Marchant;
    private String Currency;

    @Column(name = "parches_date")
    private LocalDate ParchesDate;

    @ManyToOne
    @JoinColumn(name = "UserID", referencedColumnName = "UserID",nullable = false)
    private personalinfo personalinfo;


    public String getCurrency() {
        return Currency;
    }

    public void setCurrency(String currency) {
        Currency = currency;
    }



    public personalinfo getPersonalinfo() {
        return personalinfo;
    }

    public void setPersonalinfo(personalinfo personalinfo) {
        this.personalinfo = personalinfo;
    }
    public LocalDate getParchesDate() {
        return ParchesDate;
    }

    public void setParchesDate(LocalDate parchesDate) {
        ParchesDate = parchesDate;
    }

    public String getMarchant() {
        return Marchant;
    }

    public void setMarchant(String marchant) {
        Marchant = marchant;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public String getExpenseType() {
        return ExpenseType;
    }

    public void setExpenseType(String expenseType) {
        ExpenseType = expenseType;
    }

//    public String getExpenseDesc() {
//        return expense_desc;
//    }
//
//    public void setExpenseDesc(String expense_desc) {
//      this.expense_desc = expense_desc;
//    }

//    public int getUserID() {
//        return UserID;
//    }
//
//    public void setUserID(int userID) {
//        UserID = userID;
//    }

    public int getExpenseID() {
        return ExpenseID;
    }

    public void setExpenseID(int expenseID) {
        ExpenseID = expenseID;
    }




}
