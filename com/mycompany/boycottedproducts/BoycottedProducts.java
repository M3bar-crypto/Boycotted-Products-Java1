package com.mycompany.boycottedproducts;

import java.io.*;
import java.util.*;

public class BoycottedProducts {

    public static void main(String[] args) {

        HashMap <String,Item> inventory  = new HashMap<>();
        String fileName = "boycott_inventory.txt";
        File file = new File(fileName);
         
         
        try {
            if (file.createNewFile()) {
                System.out.println("File created successfully at : " + file.getAbsolutePath());

                try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                   bw.write("pepsi diet");
                    bw.newLine();
                   bw.write("omen laptop");
                    bw.newLine();
                   bw.write("nestle");
                    bw.newLine();
                }
            } else {
                System.out.println("File already exists, Size: " + file.length() + " bytes ");
            }

          try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
                while ((line = br.readLine()) != null) {
                    String productName = line.trim().toLowerCase();
                    if (!productName.isEmpty()) {
                        Item boycottedItem = new GroceryItem(productName, "Boycotted Brand", false);
                        inventory.put(productName, boycottedItem);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("File handling error : " + e.getMessage());
        }

        try (Scanner scan = new Scanner(System.in)) {
            System.out.println("- Boycotted Products Detector -");

            while (true) {
                System.out.println("\nEnter item to find out: \nOr enter (close) to shut down the system .");
                String query = scan.nextLine().trim().toLowerCase();

                try {
                    if ("close".equalsIgnoreCase(query)) {
                        System.out.println("System shutting down . Good bye !");
                        break;
                    }

                    if (query.matches(".*\\d+.*")) {
                        throw new IllegalArgumentException("Input Error : Number are not allowed in product names !");
                    }

                    if (query.isEmpty()) {
                        System.out.println("Validation error : Input cannot be empty .");
                        continue;
                    }

                    if (inventory.containsKey(query)) {
                        
                        Item found = inventory.get(query);

                 System.out.println("Checking status...");
                        
                    System.out.println("!!! status: Boycott! This product is blacklisted X");
                        
                        System.out.println("- Product Details -");
                        
                        found.printSpec();
                        
                 System.out.println("\n");
                        
            System.out.println("Instead of it, try " + found.suggestAlternative());

                    } else {

                        System.out.println("Checking status...");
                        
                        System.out.println("status : Clean (This product is safe to support !)");
                        
                        System.out.println("Do you want to add this product to the boycott blacklist ? (yes/no): ");

                        String confirm = scan.nextLine().trim().toLowerCase();

                        if (confirm.equals("yes")) {

                            System.out.println("Is it a Grocery (1) or a Device (2)? Enter 1 or 2:");
                            String type = scan.nextLine().trim();

                            System.out.println("Enter the manufacturer / brand name: ");
                            String manufacturerName = scan.nextLine().trim();

                            Item newItem;
                            if (type.equals("2")) {
                                newItem = new DeviceItem(query, manufacturerName);
                            } else {
                                newItem = new GroceryItem(query, manufacturerName, false);
                            }

                            inventory.put(query, newItem);

                            try (BufferedWriter appendWriter = new BufferedWriter(new FileWriter(file, true))) {
                                appendWriter.write(query);
                                appendWriter.newLine();
                                System.out.println("Successfully added (" + query + ") to the blacklist permanently.");
                            } catch (IOException e) {
                                System.out.println("Failed to save to file: " + e.getMessage());
                           }
                      }
                   }
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
            }
           }
       }
    }
}