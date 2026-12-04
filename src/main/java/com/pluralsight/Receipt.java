package com.pluralsight;

import com.pluralsight.components.TotalOrder;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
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
        String folder = "src/main/resources/receipts/";

        // date and time
        LocalDateTime dateTime = LocalDateTime.now();

        // date and time formatter
        DateTimeFormatter dateTimeFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        DateTimeFormatter receiptFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // file name
        String fileName = dateTime.format(dateTimeFormat) + ".txt";

        try {
            // check if receipt exist
            File receipt = new File(folder + fileName);

            if(receipt.exists()){
                System.out.println("Receipt Already Exists, Try Again!");
                return false;
            }

            // write file and buffered
            FileWriter fileWriter = new FileWriter(folder + fileName);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            // header
            bufferedWriter.write("===============================");
            bufferedWriter.newLine();
            bufferedWriter.write("=========PIZZA PARLOR==========");
            bufferedWriter.newLine();
            bufferedWriter.write("===============================");
            bufferedWriter.newLine();

            // date and time
            bufferedWriter.write("Date and Time: " + dateTime.format(receiptFormat));
            bufferedWriter.newLine();

            // order description
            bufferedWriter.write(order.getDescription());
            bufferedWriter.newLine();

            // receipt footer
            bufferedWriter.write("===============================");
            bufferedWriter.newLine();
            bufferedWriter.write("Thank You For Visiting! Waddle On!");

            // close writer
            bufferedWriter.close();

            System.out.println("Receipt Saved!");
            return true;
        }catch (IOException e){
            System.out.println("Failed to write the receipt file.");
            e.printStackTrace();
            return false;
        }

    }
}
