package com.Ibaad.Expensetracker.Service;


import DTO.CurrencycodeANDIncomeDTO;
import DTO.ExpenseCurrencyAndAmount;
import com.Ibaad.Expensetracker.model.Expense;
import com.Ibaad.Expensetracker.model.Income_entity;
import com.Ibaad.Expensetracker.model.personalinfo;

import com.Ibaad.Expensetracker.repository.ExpenseRepository;
import com.Ibaad.Expensetracker.repository.IncomeRepository;
import com.Ibaad.Expensetracker.repository.personalInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PersonalInfoService {
    private final personalInfoRepository personalInfoRepository;
    private final IncomeRepository IncomeRepository;
    private final ExpenseRepository Expenserepository;
    private JavaMailSender mailSender;

    private record PendingOtp(String otp, Instant expiresAt) {}

    private final Map<String, PendingOtp> otpStore = new ConcurrentHashMap<>();

    //    private  Income_entity Income_entity;
    public JavaMailSender getMailSender() {
        return mailSender;
    }

    public void setMailSender(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Autowired
    public PersonalInfoService(ExpenseRepository Expenserepository, IncomeRepository incomeRepository, personalInfoRepository personalInfoRepository ,JavaMailSender mailSender){
        this.Expenserepository = Expenserepository;
        this.personalInfoRepository = personalInfoRepository;
        this.IncomeRepository = incomeRepository;
        this.mailSender = mailSender;

    }
      private  Income_entity Income_entity;
    public PersonalInfoService(personalInfoRepository personalInfoRepository, IncomeRepository incomeRepository, ExpenseRepository expenserepository, Income_entity income_entity){
        this.personalInfoRepository = personalInfoRepository;
        IncomeRepository = incomeRepository;
        Expenserepository = expenserepository;

        this.Income_entity = income_entity;
    }

    public List<personalinfo> longin(String name, String password){
        System.out.println("login");
        System.out.println(name +" "+ password);
       return personalInfoRepository.varifyPasswordAndName(name,password);

    }
    public String isDataExists(String email,String Password){
        String passwordFromDB = personalInfoRepository.findExistingSamePassword(Password);
       String EmailFromDB = personalInfoRepository.email(email);

       if (Objects.equals(email,EmailFromDB  ) && Objects.equals(passwordFromDB,Password)){
           return "Make a unique email and Password";
       }
       if (EmailFromDB != null && Objects.equals(email,EmailFromDB)){
           return "This email is already existed";
       }else if (passwordFromDB != null && Objects.equals(passwordFromDB,Password)){
           return "This Password is already existed";
       }

       return "Both are varified";
    }
    public void saveIncome(Income_entity salary, int userID){

        personalinfo user = personalInfoRepository.getUser(userID);
        salary.setPersonalinfo(user);
        IncomeRepository.save(salary);
    }
    public void saveExpense(Expense expense,int ID){
        System.out.println("it is also here");
        personalinfo UserIDForExpenseTracking = personalInfoRepository.getUser(ID);

        expense.setPersonalinfo(UserIDForExpenseTracking);
        Expenserepository.save(expense);
    }

    public Map<String,Float> getIncome(LocalDate DateFrom, LocalDate DateTo, int UserID){


        List<CurrencycodeANDIncomeDTO.CurrencyAndIncome> data = IncomeRepository.getIncome(DateFrom,DateTo,UserID);


        ArrayList<String> presortedCurrency = new ArrayList<>();
        ArrayList<String> sortedcodelist = new ArrayList<>();

        for (int i =0; i <= data.size()-1;i++){
            presortedCurrency.add(data.get(i).getCurrency());
        }

            System.out.println(presortedCurrency);

            for (String code : presortedCurrency){
                if (!sortedcodelist.contains(code)){
                    sortedcodelist.add(code);
                }
            }

            Map<String,Float> incomeAndCurrencyCodeList = new LinkedHashMap<>();

            for (String code: sortedcodelist){
                if (code == null) continue;

                float addIncome = 0;
                for( CurrencycodeANDIncomeDTO.CurrencyAndIncome item : data){
                   if (code.equals(item.getCurrency())){
                        addIncome =  item.getIncome() + addIncome;

                   }
                }
                 incomeAndCurrencyCodeList.put(code,addIncome);
            }

            System.out.println(incomeAndCurrencyCodeList);

        System.out.println("currency code "+sortedcodelist);
        return incomeAndCurrencyCodeList;
    }

    public List<ExpenseCurrencyAndAmount.getExpenseForSummary> getExpense(int UserID,LocalDate fromDate,LocalDate toDate){

        return Expenserepository.getExpense(UserID,fromDate,toDate);

    }

        public Map<String,Float> getExpenseAmount2(int UserID){
            LocalDate currentDate = LocalDate.now();

            LocalDate fromDate = currentDate.minusMonths(1);
            System.out.println("current date "+currentDate);
            System.out.println("from date "+fromDate);
             List<ExpenseCurrencyAndAmount.displayCodeAndAmount> Data = Expenserepository.getTotalAmountOfExpense(UserID,fromDate,currentDate);

                Map<String,Float> sortedCurrencyandamount= new LinkedHashMap<>();

                ArrayList<String> sortedcode = new ArrayList<>();
                for (ExpenseCurrencyAndAmount.displayCodeAndAmount Itme : Data){

                    if (!sortedcode.contains(Itme.getCurrency())){
                        sortedcode.add(Itme.getCurrency());
                    }
                }
            for (String code: sortedcode){
                if (code == null) continue;

                float addIncome = 0;
                for( ExpenseCurrencyAndAmount.displayCodeAndAmount item : Data){
                    if (code.equals(item.getCurrency())){
                        addIncome =  item.getAmount() + addIncome;

                    }
                }
                sortedCurrencyandamount.put(code,addIncome);
            }


            System.out.println("List of total amount "+sortedCurrencyandamount);

            return sortedCurrencyandamount;
        }

    public List<Expense> getEveryExpense(int userID,LocalDate Date){


        List<Expense> data = Expenserepository.getEverything(userID,Date);
//            LocalDate now = LocalDate.now();
//            if (data.isEmpty()){
//
//                Expense info = new Expense();
//                info.setExpense_desc("null");
//                info.setMarchant("null");
//                info.setAmount(0);
//                info.setCurrency("null");
//                info.setExpenseType("null");
//                info.setParchesDate(now);
//                data.add(info);
////            throw new ResponseStatusException( HttpStatus.NOT_FOUND, "No expenses found");
//        }

         return data;     // != null ? data : Collections.emptyList();
    }

    public String sendPasswordChangeOtp(personalinfo email){
        String emailFromDb = personalInfoRepository.email(email.getEmail());
        System.out.println("emailFromDb: "+emailFromDb);
        if (!Objects.equals(email.getEmail(), emailFromDb)) {
            return "Email is not valid";
        }

        String otp = String.format("%06d", new SecureRandom().nextInt(1_000_000));
        otpStore.put(email.getEmail(), new PendingOtp(otp, Instant.now().plus(Duration.ofMinutes(5))));

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email.getEmail());
        message.setSubject("YourExpenseTracker OTP verification");
        message.setText("Your OTP is " + otp + ". It expires in 5 minutes.");
        message.setFrom("ibaadulhassan921@gmail.com");
        mailSender.send(message);

        return "Verify your email";
    }

    public String confirmChangePassword(String email, String newPassword, String otp) {
        PendingOtp pending = otpStore.get(email);
        if (pending == null || Instant.now().isAfter(pending.expiresAt())) {
            otpStore.remove(email);
            return "OTP expired or not found";
        }

        if (!Objects.equals(pending.otp(), otp)) {
            return "Invalid OTP";
        }

//        String emailFromDb = personalInfoRepository.email(email);
//        if (!Objects.equals(email, emailFromDb)) {
//            return "Email is not valid";
//        }

        // Check against this user's own stored password hash, not across all users
        String currentHash = personalInfoRepository.findExistingSamePassword(email);
        if (currentHash != null && currentHash.equals(newPassword)){
            return "New password must be different from your current password";
        }
        String password = personalInfoRepository.password(newPassword);
            if (Objects.equals(password,newPassword)){
                return "New password must be different from your current password";
            }
        ;
        personalInfoRepository.updatePassword(newPassword,email);
        otpStore.remove(email);

        return "Password updated successfully";
    }



}


