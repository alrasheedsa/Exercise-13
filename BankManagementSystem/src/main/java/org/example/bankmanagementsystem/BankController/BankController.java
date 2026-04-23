package org.example.bankmanagementsystem.BankController;

import org.example.bankmanagementsystem.ApiResponse.ApiResponse;
import org.example.bankmanagementsystem.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/bank")
public class BankController {

    ArrayList<Customer> customersArr = new ArrayList<>();

    // Get all customers
    @GetMapping("/get")
    public ArrayList<Customer> getCustomers() {
        return customersArr;
    }

    // Add customer
    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customer customer) {
        customersArr.add(customer);
        return new ApiResponse("success");
    }

    // Update customer
    @PutMapping("/update/{id}")
    public ApiResponse updateCustomer(@PathVariable int id, @RequestBody Customer customer) {
        for (int i = 0; i < customersArr.size(); i++) {
            if (customersArr.get(i).getId() == id) {
                customersArr.set(i, customer);
                return new ApiResponse("success");
            }
        }return new ApiResponse("fail");
    }

    // Delete customer
    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteCustomer(@PathVariable int id) {
        for (Customer c : customersArr) {
            if (c.getId() == id) {
                customersArr.remove(c);
                return new ApiResponse("success");
            }
        }return new ApiResponse("fail");
    }

    // Deposit
    @PutMapping("/deposit/{id}")
    public ApiResponse deposit(@PathVariable int id, @RequestBody double amount) {
        for (Customer customer : customersArr) {
            if (customer.getId() == id) {
                customer.setBalance(customer.getBalance() + amount);
                return new ApiResponse("Deposit successful");
            }
        }return new ApiResponse("Customer not found");
    }

    // Withdraw
    @PutMapping("/withdraw/{id}")
    public ApiResponse withdrawMoney(@PathVariable int id, @RequestBody double withdrawAmount) {
        for (Customer c : customersArr) {
            if (c.getId() == id) {

                if (c.getBalance() < withdrawAmount) {
                    return new ApiResponse("fail low balance");
                }
                c.setBalance(c.getBalance() - withdrawAmount);
                return new ApiResponse("withdraw successful");
            }
        }return new ApiResponse("customer not found");
    }



}
