package com.example.applebanksystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class RegistrationController {

    @FXML private TextField regIdField;
    @FXML private TextField regNameField;
    @FXML private TextField regDobField;
    @FXML private TextField regAddressField;
    @FXML private TextField regEmailField;
    @FXML private TextField regPostalField;
    @FXML private TextField regIncomeField;
    @FXML private TextField regEmploymentField;
    @FXML private TextField regPhoneField;
    @FXML private ComboBox<String> regAccountTypeCombo;

    @FXML
    public void continueAction(ActionEvent event) {

        String idNumber = regIdField.getText().trim();
        String fullName = regNameField.getText().trim();
        String dob = regDobField.getText().trim();
        String address = regAddressField.getText().trim();
        String email = regEmailField.getText().trim();
        String postal = regPostalField.getText().trim();
        String income = regIncomeField.getText().trim();
        String employment = regEmploymentField.getText().trim();
        String phone = regPhoneField.getText().trim();

        if (idNumber.isEmpty() || fullName.isEmpty() || email.isEmpty()) {

            System.out.println("Please fill all required fields.");
            return;
        }

        CustomerController customerController = new CustomerController();

        Customer customer = customerController.registerCustomer(
                idNumber,
                fullName,
                dob,
                address,
                email,
                postal,
                income,
                employment,
                phone
        );

        String accountType = regAccountTypeCombo.getValue();
        String password = "1234";
        Account account;


        if (accountType.equals("Savings Account")) {

            account = new SavingsAccount("ACC001",password,customer
            );

        } else if (accountType.equals("Investment Account")) {

            account = new InvestmentAccount(
                    "ACC001",
                    password,
                    customer,
                    500.00
            );

        } else {

            account = new ChequeAccount(
                    "ACC001",
                    password,
                    customer
            );
        }

        System.out.println("Customer Registered");
        System.out.println("Customer Name: " + customer.getFullName());

        System.out.println("Account Number: " + account.getAccountNumber());

        System.out.println("Account Type: " + accountType);
    }
}
