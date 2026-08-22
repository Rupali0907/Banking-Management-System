package com.youtube.bank.service;
import com.youtube.bank.entity.User;
import com.youtube.bank.repository.UserRepository;

import java.util.List;
import java.util.Map;

public class UserService {

    private UserRepository userRepository = new UserRepository();

    public void printUsers(){
        userRepository.printUsers();
    }

    public User login(String username, String password){
        return userRepository.login(username,password);

    }
    public boolean addNewCustomer(String username, String password, String contact){
        return userRepository.addNewCustomer(username,password,contact);
    }
    public Double checkBankBalance(String userID){
       return  userRepository.checkBankBalance(userID);
    }
    public User getUser(String userID){
        return userRepository.getUser(userID);
    }
    public boolean transferAmount(String userID,String payeeUserID, Double amount){
        return userRepository.transferAmount(userID,payeeUserID,amount);
    }
    public void printTransaction(String userID){
        userRepository.printTransaction(userID);
    }
    public void raiseChequebookRequest(String userID) {
        userRepository.raiseChequebookRequest(userID);
    }
    public Map<String, Boolean> getAllChequeRequest(){
        return userRepository.getAllChequeRequest();
    }
    public List<String> getUserIDForChequeBookRequest(){
        return userRepository.getUserIDForChequeBookRequest();
    }
    public void appovedChequeBookRequest(String userID){
        userRepository.appovedChequeBookRequest(userID);
    }

}
