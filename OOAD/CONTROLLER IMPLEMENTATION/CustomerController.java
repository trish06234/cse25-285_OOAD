public class CustomerController {

    public Customer registerCustomer(String idNumber,String fullName,String dob,String address,String email,String phone) {

        return new Customer(idNumber,fullName,dob,address,email,phone);
    }

    public void displayCustomer(Customer customer) {

        System.out.println("ID Number: " + customer.getIdNumber());

        System.out.println("Name: " + customer.getFullName());

        System.out.println("Email: " + customer.getEmail());
    }
}