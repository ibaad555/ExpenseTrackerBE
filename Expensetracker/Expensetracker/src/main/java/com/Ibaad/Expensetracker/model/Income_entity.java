package com.Ibaad.Expensetracker.model;

import jakarta.persistence.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Optional;

@Entity
@Table(name = "income")
public class Income_entity {
  public Income_entity(){

  }

    public int getIncomeID(){
        return IncomeID;
    }

    public void setIncomeID(int incomeID) {
        IncomeID = incomeID;
    }





    public String getIncomeType() {
        return IncomeType;
    }

    public void setIncomeType(String incomeType) {
        IncomeType = incomeType;
    }

    public float getIncome() {
        return Income;
    }

    public void setIncome(float income) {
        Income = income;
    }

    public String getCurrency() {
        return Currency;
    }

    public void setCurrency(String currency) {
        Currency = currency;
    }

    public LocalDate getSalaryReciveDate() {
        return SalaryReciveDate;
    }

    public void setSalaryReciveDate(LocalDate salaryReciveDate) {
        SalaryReciveDate = salaryReciveDate;
    }


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int IncomeID;

      //  private int UserID;
        private String IncomeType;
        private float Income;
        private String Currency;
        @Column(name = "salary_recive_date")
        private LocalDate SalaryReciveDate;
    @ManyToOne
    @JoinColumn(name = "UserID", referencedColumnName = "UserID", nullable = false)
    private personalinfo personalinfo;

    public personalinfo getPersonalinfo() {
        return personalinfo;
    }

    public void setPersonalinfo(personalinfo personalinfo) {
        this.personalinfo = personalinfo;
    }



//    public int getUserID() {
//        return UserID;
//    }
//
//    public void setUserID(int userID) {
//        UserID = userID;
//    }


}
