package com.mybank.tui;

import com.mybank.domain.Bank;
import com.mybank.domain.Customer;
import java.util.Scanner;

public class CLIdemo {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

    while (true) {
        System.out.print("bank> ");
        String line = scanner.nextLine().trim();
        
        if (line.isEmpty()) continue;
        
        if (line.equals("exit") || line.equals("e")) {
            System.out.println("Bye!");
            break;
        }
        
        if (line.equals("help") || line.equals("h")) {
            System.out.println("Available commands:");
            System.out.println("  cus / s - show customers");
            System.out.println("  exit / e - exit");
        } else if (line.equals("cus") || line.equals("s")) {
            System.out.println("Customer list:");
            for (int i = 0; i < Bank.getNumberOfCustomers(); i++) {
                Customer c = Bank.getCustomer(i);
                System.out.println((i + 1) + ". " + c.getFirstName() + " " + c.getLastName());
            }
        } else {
            System.out.println("Unknown command. Type 'h' for help.");
        }
    }
    scanner.close();
}
}