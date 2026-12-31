package DTO;

public class CurrencycodeANDIncomeDTO {

    public static class CurrencyAndIncome {
        private float income;
        private String currency;

        // Matches your exact JPQL query: (i.Income, i.Currency)
        public CurrencyAndIncome(float income, String currency) {
            this.income = income;
            this.currency = currency;
        }

        // Default no-arg constructor (good practice for Jackson/JSON serialization)
        public CurrencyAndIncome() {
        }

        public float getIncome() {
            return income;
        }

        public void setIncome(float income) {
            this.income = income;
        }

        public String getCurrency() {
            return currency;
        }

        public void setCurrency(String currency) {
            this.currency = currency;
        }
    }
}

