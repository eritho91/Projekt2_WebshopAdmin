package se.iths.erik.projekt2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInterface{
    Scanner sc = new Scanner(System.in);

    public String stringPrompt(String prompt){
        System.out.print(prompt);
        return sc.nextLine();
    }

    public int intPrompt(String prompt){
        while(true){
            System.out.print(prompt);
            try{
                int input = sc.nextInt();
                sc.nextLine();
                return input;
            } catch (InputMismatchException e){
                sc.nextLine();
                System.out.println("Invalid input.");
            }
        }
    }

    public void mainMenu(){
        System.out.println("""
                    1. Add product
                    2. Display inventory
                    3. Search product
                    4. Exit""");
    }

    public String addProductPrints(String message){
        return switch(message){
            case "category" -> "Select category:\n1. Apparel\n2. Accessories\n3. Music\n";
            case "articleid"-> "Enter article ID (****): ";
            case "title"-> "Enter title: ";
            case "price"-> "Enter price: ";
            case "description"-> "Enter description: ";
            default->"";
        };
    }

    public void printProductInfo(Product product){
        System.out.println(
                "Category: " + product.category()
                        + "\nArticle ID: " + product.getArticleID()
                        + "\nTitle: " + product.getTitle()
                        + "\nPrice: $" + product.getPrice()
                        + "\nDescription: " + product.getDescription()
                        + "\n");
    }
}
