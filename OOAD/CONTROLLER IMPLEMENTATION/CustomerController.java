package com.example.applebanksystem;

public class CustomerController {

    public Customer registerCustomer(
            String idNumber,
            String fullName,
            String dateOfBirth,
            String address,
            String email,
            String postal,
            String income,
            String employment,
            String phone) {

        return new Customer(
                idNumber,
                fullName,
                dateOfBirth,
                address,
                email,
                postal,
                income,
                employment,
                phone
        );
    }

    public void displayCustomer(Customer customer) {

        System.out.println("ID Number: "
                + customer.getIdNumber());

        System.out.println("Full Name: "
                + customer.getFullName());

        System.out.println("Date Of Birth: "
                + customer.getDateOfBirth());

        System.out.println("Address: "
                + customer.getAddress());

        System.out.println("Email: "
                + customer.getEmail());

        System.out.println("Postal Address: "
                + customer.getPostal());

        System.out.println("Income Source: "
                + customer.getIncome());

        System.out.println("Employment Details: "
                + customer.getEmployment());

        System.out.println("Phone Number: "
                + customer.getPhone());
    }
}
