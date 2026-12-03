package com.pluralsight;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Receipt {

    // save receipt
    public static boolean saveReceipt(TotalOrder order) {
        // order has products
        if (!order.hasProducts()){
            System.out.println("Order is empty!");
            return false;
        }

        // folder path
        String folder = "receipts/";

        // create folder
        File receiptFolder = new File(folder);

        if(!receiptFolder.exists()){
            if(!receiptFolder.mkdir()){
                System.out.println("Could not create receipt folder!");
                return false;
            }
        }

        // date and time
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();

        // date and time formatter
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HHmmss");

        // file name
        String fileName = date.format(dateFormat) + "-" + time.format(timeFormat) + ".txt";

        try {
            // create receipt file
            // check if file exist
            // write file and buffered
            // header
            // date and time
            // order description
            // receipt footer
            // close writer


            System.out.println("Receipt Saved!");
            return true;
        }catch (IOException e){
            System.out.println("Failed to write the receipt file.");
            e.printStackTrace();
            return false;
        }

    }
}
