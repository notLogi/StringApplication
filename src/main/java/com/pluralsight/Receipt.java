package com.pluralsight;

public class Receipt {
    public static void main(String[] args) {
        String itemName = "paper";
        double itemPrice = 4.99;
        int itemQuantity = 5;
        System.out.println("You bought " + itemQuantity + " stacks of " + itemName + " for $" + itemPrice);
    }
}
