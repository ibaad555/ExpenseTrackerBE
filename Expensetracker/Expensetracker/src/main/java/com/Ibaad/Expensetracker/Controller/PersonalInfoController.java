package com.Ibaad.Expensetracker.Controller;

import DTO.CurrencycodeANDIncomeDTO;
import DTO.ExpenseCurrencyAndAmount;
import com.Ibaad.Expensetracker.Service.PersonalInfoService;
import com.Ibaad.Expensetracker.model.Expense;
import com.Ibaad.Expensetracker.model.Income_entity;
import com.Ibaad.Expensetracker.model.personalinfo;
import com.Ibaad.Expensetracker.repository.personalInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.events.Event;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

//@CrossOrigin(origins = "http://localhost:63342")
@RestController
@RequestMapping("/api/Expensetracker")

public class PersonalInfoController {



    private final personalInfoRepository PersonalInfoRepository;
   private PersonalInfoService personalInfoService;
        @Autowired
    public PersonalInfoController(personalInfoRepository personalInfoRepository, PersonalInfoService personalInfoService) {
        this.PersonalInfoRepository = personalInfoRepository;
        this.personalInfoService = personalInfoService;
    }


///api/Expensetracker/varifyUser
   @PostMapping("/varifyUser")
   public List<personalinfo> getPasswordAndName(@RequestBody personalinfo credentials){

    return personalInfoService.longin(credentials.getUserName(), credentials.getPassword());

    }
    @PostMapping("/saveData/{email}")
    public String varifiyPasswordAndEmail(@PathVariable String email, @RequestBody String Password){
        System.out.println(email);
        System.out.println(Password);
        return personalInfoService.isDataExists(email, Password);
    }

    @PostMapping("/savenewUser")
    public void createAccount (@RequestBody personalinfo AllData){
        PersonalInfoRepository.save(AllData);
    }


    @PostMapping("/saveSalary/{userID}")//{userID}//@PathVariable int userID
    public void getSalaryFromUser(@RequestBody Income_entity Salary, @PathVariable int userID ){
         personalInfoService.saveIncome(Salary,userID);
    }

    @PostMapping("/SaveExpense/{ID}")
    public void saveExpense( @RequestBody Expense ExpenseData,@PathVariable int ID){
        System.out.println("yes it is here "+ ExpenseData.getMarchant());
       personalInfoService.saveExpense(ExpenseData,ID);
    }

    @GetMapping("/displayMonthlyIncome/{UserID}")
    public Map<String, Float> displayIncome(@PathVariable int UserID ){
//        System.out.println(UserId);
       LocalDate DateTo = LocalDate.now();

       LocalDate DateFrom = DateTo.minusMonths(1);
       return personalInfoService.getIncome(DateFrom,DateTo,UserID);

    }
    @GetMapping("/LastWeakExpense/{UserID}")
    public List<ExpenseCurrencyAndAmount.getExpenseForSummary> getAmountofExpense(@PathVariable("UserID") int ID,
                                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
                                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate
                                         ){
        System.out.println(fromDate);
        System.out.println(toDate);
        System.out.println();

        List<ExpenseCurrencyAndAmount.getExpenseForSummary> data = personalInfoService.getExpense(ID,fromDate,toDate);

//        System.out.println(data.getFirst());
        return data;
    }


    //      /api/Expensetracker/AmountOfExpense2/{UserID}
    @GetMapping("/AmountOfExpense2/{UserID}")
    public Map<String, Float> getAmountofExpense2(@PathVariable("UserID") int ID){

        return personalInfoService.getExpenseAmount2(ID);
    }

    @GetMapping("/SpecificDayExpense/{ID}")
    public List<Expense> getEveryExpense(@PathVariable int ID,@RequestBody Expense Date){
       return personalInfoService.getEveryExpense(ID,Date.getParchesDate());

    }

    @PostMapping("/Useraccount/PasswordChanges")
    public String changePassword(@RequestBody personalinfo email){
        System.out.println(email.getEmail());
       return personalInfoService.sendPasswordChangeOtp(email);

    }

    @PutMapping("/user/changepassword/{OTP}")
    public String ConformotpAndChangePassword(@PathVariable String OTP, @RequestBody personalinfo passwordAndMail){

       return personalInfoService.confirmChangePassword(passwordAndMail.getEmail(),passwordAndMail.getPassword(),OTP);

    }
        //    public String generateotp(){
//        SecureRandom OtpGenerator = new SecureRandom();
//        int otp = 100000 + OtpGenerator.nextInt(900000);
//        return String.valueOf(otp);
//    }
//    @GetMapping("/test")
//    public String test() {
//        return "Controller is working!";
//    }
}
