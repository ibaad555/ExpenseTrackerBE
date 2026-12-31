package DTO;

import java.time.LocalDate;

public class ExpenseCurrencyAndAmount {


    public static class displayCodeAndAmount{
        private float amount;
        private String currency;
        public displayCodeAndAmount(float amount,String currency){
            this.currency = currency;
            this.amount = amount;
        }
        public displayCodeAndAmount(){

        }

        public float getAmount() {
            return amount;
        }

        public void setAmount(float amount) {
            amount = amount;
        }

        public String getCurrency() {
            return currency;
        }

        public void setCurrency(String currency) {
            this.currency = currency;
        }
    }

    public static class getExpenseForSummary{
        private float amount;
        private String Currency;
        private String expense_desc;
        private String ExpenseType;
        private String Marchant;
        private LocalDate ParchesDate;

        public void getExpenseForSummary(String expense_desc,String Marchant,float amount, String cCurrencyurrency,String ExpenseType,LocalDate ParchesDate){
            this.Currency = Currency;
            this.amount = amount;
            this.expense_desc = expense_desc;
            this.ExpenseType = ExpenseType;
            this.Marchant = Marchant;
            this.ParchesDate = ParchesDate;
        }
        public void getExpenseForSummary(){

        }
        public String getExpense_desc() {
            return expense_desc;
        }

        public void setExpense_desc(String expense_desc) {
            this.expense_desc = expense_desc;
        }

        public String getExpenseType() {
            return ExpenseType;
        }

        public void setExpenseType(String expenseType) {
            ExpenseType = expenseType;
        }

        public String getMarchant() {
            return Marchant;
        }

        public void setMarchant(String marchant) {
            Marchant = marchant;
        }

        public LocalDate getParchesDate() {
            return ParchesDate;
        }

        public void setParchesDate(LocalDate parchesDate) {
            ParchesDate = parchesDate;
        }

        public getExpenseForSummary(String expense_desc,String Marchant,float amount, String Currency,String ExpenseType,LocalDate ParchesDate) {
            this.expense_desc = expense_desc;
            this.Marchant = Marchant;
            this.amount = amount;
            this.Currency = Currency;
            this.ExpenseType = ExpenseType;
            this.ParchesDate = ParchesDate;
        }

        public float getAmount() {
            return amount;
        }

        public void setAmount(float amount) {
            amount = amount;
        }

        public String getCurrency() {
            return Currency;
        }

        public void setCurrency(String Currency) {
            this.Currency = Currency;
        }
    }
}
