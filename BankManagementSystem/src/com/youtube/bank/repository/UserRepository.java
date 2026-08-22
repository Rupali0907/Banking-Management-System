package com.youtube.bank.repository;

import com.youtube.bank.entity.Transaction;
import com.youtube.bank.entity.User;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class UserRepository {

    private static Set<User> users = new HashSet<>();
    private static List<Transaction> transactions = new ArrayList<>();
    Map<String,Boolean> chequebookRequest = new HashMap<>();

    static {

        User user1 = new User("admin", "admin", "1234567898", "admin", 0.0);
        User user2 = new User("user2", "user2", "1234555598", "user", 1000.0);
        User user3 = new User("user3", "user3", "1224567898", "user", 2000.0);
        User user4 = new User("user4", "user4", "1224577898", "user", 2000.0);

        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);
    }

    public void appovedChequeBookRequest(String userID){
        if(chequebookRequest.containsKey(userID)){
            chequebookRequest.put(userID, true);
        }
    }
    public List<String> getUserIDForChequeBookRequest(){
        List<String> userIDs = new ArrayList<>();

        for(Map.Entry<String, Boolean> entry : chequebookRequest.entrySet()){
            if(!entry.getValue()){
                userIDs.add(entry.getKey());
            }
        }
        return userIDs;
    }

    public void raiseChequebookRequest(String userID) {
        chequebookRequest.put(userID, false);
    }
    public Map<String, Boolean> getAllChequeRequest(){
        return chequebookRequest;
    }

    public boolean transferAmount(String userID,String payeeUserID, Double amount){

        boolean isdebit = debit(userID,amount,payeeUserID);
       boolean iscredit = credit(payeeUserID,amount,userID);

       return isdebit && iscredit;
    }

    private boolean debit(String userID, Double amount, String payeeUserID){
        User user = getUser(userID);
        Double accountBalance = user.getAccountBalance();

        users.remove(user);

        Double finalBalance = accountBalance - amount;
        user.setAccountBalance(finalBalance);

        Transaction transaction = new Transaction(
                LocalDate.now(),
                payeeUserID,
                amount,
                "debit",
                accountBalance,
                finalBalance,
                userID
        );
        System.out.println(transaction);
        transactions.add(transaction);

        return users.add(user);
    }

    private boolean credit(String payeeUserID, Double amount,String userID ){
        User user = getUser(payeeUserID);
        Double accountBalance = user.getAccountBalance();

        users.remove(user);

        Double finalBalance = accountBalance + amount;
        user.setAccountBalance(finalBalance);

        Transaction transaction = new Transaction(
                LocalDate.now(),
                userID,
                amount,
                "credit",
                accountBalance,
                finalBalance,
                payeeUserID
        );

        System.out.println(transaction);
        transactions.add(transaction);

        return users.add(user);
    }
    public void printTransaction(String userID){
        List<Transaction> filteredTransactions = transactions.stream().filter(transaction -> transaction.getTransactionPerformedBy().equals(userID)).collect(Collectors.toList());

        System.out.println("Date\t User ID\t Amount\t Type\t Initial Balance\t Final Balance");
        System.out.println("________________________________________________________________");

        for(Transaction t : filteredTransactions){
            System.out.println(t.getTransactionDate()
                    +"\t"+t.getTransactionUserID()
                    +"\t"+t.getTransactionAmount()
                    +"\t"+t.getTransactionType()
                    +"\t\t"+t.getInitialBalance()
                    +"\t\t"+t.getFinalBalance()
            );

        }
        System.out.println("_______________________________________________________________");
    }



    public User getUser (String userID) {
        List<User> result = users.stream().filter(user -> user.getUsername().equals(userID)).collect(Collectors.toList());
            if(!result.isEmpty()){
                return result.get(0);
            }
            return null;
    }
    public Double checkBankBalance(String userID){

        List<User> result = users.stream().filter(user -> user.getUsername().equals(userID)).collect(Collectors.toList());

        if(!result.isEmpty()){
            return result.get(0).getAccountBalance();
        }
        else{
            return null;
        }
    }

    public void printUsers(){
        System.out.println(users);
    }
    public User login(String username, String password){
        List<User> finalList = users.stream()
                .filter(user -> user.getUsername().equals(username) && user.getPassword().equals(password))
                .collect(Collectors.toList());

        if(!finalList.isEmpty()){
            return finalList.get(0);
        }
        else{
            return null;
        }

    }
    public boolean addNewCustomer(String username, String password, String contact){
        User user = new User(username,password,contact,"user", 500);
        return users.add(user);
    }
}
