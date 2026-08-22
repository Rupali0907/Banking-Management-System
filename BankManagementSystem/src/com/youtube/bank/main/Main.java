package com.youtube.bank.main;

import com.youtube.bank.entity.User;
import com.youtube.bank.service.UserService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    static Main main = new Main();
    static UserService userService = new UserService();

    public static void main(String[] args){
        while(true) {
             System.out.println("Enter your Username");
             String username = scanner.next();

             System.out.println("Enter your Password");
             String password = scanner.next();

             User user = userService.login(username, password);
             if (user != null && user.getRole().equals("admin")) {
                 main.initAdmin();
             } else if (user != null && user.getRole().equals("user")) {
                 main.initCustomer(user);
             } else {
                 System.out.println("Logged in failed");
             }
         }
    }

    private void initAdmin(){

        boolean flag = true;
        String userID = "";

        while(flag){
            System.out.println("1.Exit/Logout");
            System.out.println("2.Create a new customer");
            System.out.println("3.See all the transactions");
            System.out.println("4.Check bank balance");
            System.out.println("5.Approve cheque book request");


            int selectedOption = scanner .nextInt();

            switch (selectedOption){
                case 1:
                    flag = false;
                    System.out.println("You have succesfully logged out.....");
                    break;
                case 2:
                    main.addNewCustomer();
                    break;
                case 3:
                    System.out.println("Enter customer id");
                    userID = scanner.next();
                    printTransactions(userID);
                    break;
                case 4:
                    System.out.println("Enter customer id");
                     userID = scanner.next();
                     Double accountBalance = checkBankBalance(userID);
                    System.out.println("Your account banace is " +accountBalance);
                case 5:
                    List<String> userIDs = getUserIDForChequeBookRequest();
                    System.out.println("Please select user Id from below");
                    System.out.println(userIDs);

                    userID = scanner.next();
                    appovedChequeBookRequest(userID);

                    System.out.println("Check book request is approved...");

                    break;
                default :
                    System.out.println("Wrong Choice");
            }
        }

    }
    private void appovedChequeBookRequest(String userID){
        userService.appovedChequeBookRequest(userID);

    }
    private List<String> getUserIDForChequeBookRequest(){
        return userService.getUserIDForChequeBookRequest();
    }

    private void addNewCustomer(){
        System.out.println("Enter username");
        String username = scanner.next();

        System.out.println("Enter password");
        String password = scanner.next();

        System.out.println("Enter contact number");
        String contact = scanner.next();

        boolean result = userService.addNewCustomer(username,password,contact);

        if(result){
            System.out.println("Customer account is created");
        }
        else{
            System.out.println("Customer account creation failed.....");
        }

    }
    private void initCustomer(User user){
        boolean flag = true;

        while(flag){
            System.out.println("1.Exit/Logout");
            System.out.println("2.Check bank balance");
            System.out.println("3.Fund Transfer");
            System.out.println("4.See all Transaction");
            System.out.println("5.Raise check book request");


            int selectedOption = scanner.nextInt();

            switch (selectedOption){
                case 1:
                    flag = false;
                    System.out.println("You have succesfully logged out.....");
                    break;
                case 2:
                    Double balance = main.checkBankBalance(user.getUsername());
                    if(balance != null){
                        System.out.println("Your bank balance is "+balance);
                    }
                    else{
                        System.out.println("Check your Username");
                    }
                    break;
                case 3:
                    main.fundTransfer(user);
                    break;
                case 4:
                    main.printTransactions(user.getUsername());
                    break;
                case 5:
                    String userID = user.getUsername();
                    Map<String, Boolean> map = getAllChequeRequest();

                    if(map.containsKey(userID) && map.get(user.getUsername())){
                        System.out.println("You have already raised a request and it is already approved");
                    }
                    else if (map.containsKey(userID) && !map.get(userID)){
                        System.out.println("You have already raised a request and it is pending for approved");
                    }
                    else{
                        raiseChequebookRequest(userID);
                        System.out.println("Request raised successfully....");
                    }
                    break;
                default :
                    System.out.println("Wrong Choice");
            }
        }

    }

    private Map<String, Boolean> getAllChequeRequest(){
        return userService.getAllChequeRequest();
    }

    private void raiseChequebookRequest(String userID){
        userService.raiseChequebookRequest(userID);

    }

    private void printTransactions(String userID){
        userService.printTransaction(userID);
    }

    private void fundTransfer(User userDetails){

        System.out.println("Enter payee account user ID");
        String payeeAccountID = scanner.next();

        User user = getUser(payeeAccountID);

        if(user != null){
            System.out.println("Enter amount to transfer");
            Double amount = scanner.nextDouble();

            Double userAccountBalance = checkBankBalance(userDetails.getUsername());
            if(userAccountBalance >= amount){
                boolean result = userService.transferAmount(userDetails.getUsername(),payeeAccountID,amount);

                if(result){
                    System.out.println("Amount transfer successfully");
                }
                else{
                    System.out.println("Transfer failed");
                }
            }else{
                System.out.println("Your balance is in sufficient: "+userAccountBalance);
            }
        }
        else{
            System.out.println("Please Enter valid Username");
        }
    }

    private User getUser(String userID) {
        return userService.getUser(userID);
    }

    private Double checkBankBalance(String userID){
       return userService.checkBankBalance(userID);
    }

}
