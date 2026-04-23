
//basic operations and clear different page
// forr scientific calculations and base to save last calculations 
//allow labelling the page like user creates a bill or monthly spent

import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
class Calculator{
    //function to ask if calculation done in arithmetic is expense? and nevertheless save it
    static void handleExpense(Scanner sc, double result) {
    System.out.print("Is this an expense? (yes/no): ");
    String isExpense = sc.next();

    if(isExpense.equalsIgnoreCase("yes")) {
        sc.nextLine();

        String label;
        do {
            System.out.print("Enter category: ");
            label = sc.nextLine().trim();

            if(label.isEmpty()) {
                System.out.println("Category cannot be empty!");
            }
        } while(label.isEmpty());

        String output = label + "," + result;
        saveToHistory(output);

        System.out.println("Saved: " + label + " = " + result);
        } else {
            System.out.println("Result = " + result);
        }
    }
    //to save past calculations in history specifically view history section
    static void saveToHistory(String data) {
        try{
            FileWriter fw= new FileWriter("history.txt",true); // true=append
            fw.write(data + "\n");
            fw.close();
        } catch(IOException e) {
            System.out.println("Error saving history");
        }
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
    //main
        do{
    System.out.println("\n===== MAIN MENU =====");
    System.out.println("1. Basic Calculator");
    System.out.println("2. Scientific Calculator");
    System.out.println("3. View History");
    System.out.println("4. Exit");
    // input for menu    
    System.out.print("Enter your choice: ");
    choice = sc.nextInt();
     switch (choice) {
    case 1: //basic calculations
        System.out.println("Basic Calculator selected");
        System.out.println("\n--- Basic Calculator ---");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Back");
         System.out.print("Enter Arithmetic choice: ");
        int ariChoice = sc.nextInt();
//Switch case to handle arithmetic
        switch(ariChoice){
        case 1: { 
        System.out.println("Addition selected");
        System.out.print("Enter First Operand: ");
        double a = sc.nextDouble();
        System.out.print("Enter Second Operand: ");
        double b = sc.nextDouble();
        double result = a+b;
        handleExpense(sc, result);
        }
        break;

        case 2: { 
        System.out.println("Subtraction selected");
        System.out.print("Enter First Operand: ");
        double a = sc.nextDouble();
        System.out.print("Enter Second Operand: ");
        double b = sc.nextDouble();
        double result = a-b; 
        handleExpense(sc, result);
        }
        break;

        case 3: { 
        System.out.println("Multiplication selected");
        System.out.print("Enter First Operand: ");
        double a = sc.nextDouble();
        System.out.print("Enter Second Operand: ");
        double b = sc.nextDouble();
        double result = a*b;
        handleExpense(sc, result);
        }
        break;

        case 4: { 
        System.out.println("Division selected");
        System.out.print("Enter First Operand: ");
        double a = sc.nextDouble();
        System.out.print("Enter Second Operand: ");
        double b = sc.nextDouble();
        if(b == 0){
            System.out.println("Division by zero is not permissible");
        }else{
            double result = a/b;
        handleExpense(sc, result);
        }
        }
        break;

        case 5:
        System.out.println("Exiting...");
        break;

        default:
        System.out.println("Invalid choice");
        }
        break; //break main case 1
    //-------------------------------------------------------------------------
    case 2://trignometery
        System.out.println("Scientific Calculator selected");
        System.out.println("\n--- Scientific Calculator ---");
        System.out.println("1. sin");
        System.out.println("2. cos");
        System.out.println("3. tan");
        System.out.println("4. Polar to Rectangular");
        System.out.println("5. Rectangular to Polar");
    //taking input for scientific calculations
        System.out.print("Enter scientific choice: ");
        int sciChoice = sc.nextInt();
        switch(sciChoice){
            case 1:{
            System.out.println("sin selected");
            System.out.print("Enter angle in degrees: ");
            double angle = sc.nextDouble();

            double rad = Math.toRadians(angle);   // convert as java take angle by default in degree
            double result = Math.sin(rad);        // apply sin

            String output = "sin(" + angle + ") = " + result;
            System.out.println(output);
            saveToHistory(output);
            break;
            }
            case 2:{
            System.out.println("cos selected");
            System.out.print("Enter angle in degrees: ");
            double angle = sc.nextDouble();

            double rad = Math.toRadians(angle);   // convert
            double result = Math.cos(rad);        // apply cos

            String output = "cos(" + angle + ") = " + result;
            System.out.println(output);
            saveToHistory(output);
            break;
            }
            case 3:{
            System.out.println("tan selected");
            System.out.print("Enter angle in degrees: ");
            double angle = sc.nextDouble();

            double rad = Math.toRadians(angle);   // convert
            double result = Math.tan(rad);        // apply tan

            String output = "tan(" + angle + ") = " + result;
            System.out.println(output);
            saveToHistory(output);
            break;
            }
            case 4:{
            System.out.println("Polar to Rectangular selected");
            System.out.print("Enter radius (r): ");
            double r = sc.nextDouble();

            System.out.print("Enter angle (in degrees): ");
            double angle = sc.nextDouble();
            double rad = Math.toRadians(angle);

            double x = r * Math.cos(rad);
            double y = r * Math.sin(rad);
            String output = "x = " + x +" y = " + y;
            System.out.println(output);
            saveToHistory(output);
            break;
            }
            case 5:{
            System.out.println("Rectangular to Polar selected");
            System.out.print("Enter x and y: ");
            double x= sc.nextDouble();
            double y= sc.nextDouble();

            double r = Math.sqrt(x*x + y*y);
            double theta = Math.atan(y/x);
            theta = Math.toDegrees(theta);

            System.out.println("r = " + r);
            String output = "theta = " + theta + " degrees";
            System.out.println(output);
            saveToHistory(output);
            break;
            }
            default:
            System.out.println("Invalid scientific choice");
        }
        break;//for 2 main
    //--------------------------------------------------------------------------------------
    case 3: {// history view , clear, total
        int histChoice;
        do {
        System.out.println("\n--- History Menu ---");
        System.out.println("1. View History");
        System.out.println("2. Clear History");
        System.out.println("3. Total Of Each Category");
        System.out.println("4. Back");

        System.out.print("Enter choice: ");
        histChoice = sc.nextInt();

        switch (histChoice) {
        case 1: {
                System.out.println("\n--- History ---");
                try {
                    java.io.File file = new java.io.File("history.txt");
                    Scanner fileReader = new Scanner(file);

                    while (fileReader.hasNextLine()) {
                        System.out.println(fileReader.nextLine());
                    }
                    fileReader.close();
                } catch (Exception e) {
                    System.out.println("No history found.");
                }
                break;
        }

        case 2: {
               System.out.print("Are you sure? (yes/no): ");
               String confirm = sc.next();
               if(confirm.equalsIgnoreCase("yes")) {
                   try {
                         FileWriter fw = new FileWriter("history.txt");
                         fw.write("");
                         fw.close();
                    System.out.println("History cleared successfully.");
                    } catch (IOException e) {
                    System.out.println("Error clearing history.");
                 }
               } else {
                          System.out.println("Cancelled.");
                }
                break;
        }

        case 3: {
               
                double total = 0;
                 java.util.HashMap<String, Double> totals = new java.util.HashMap<>();

                  try {
                java.io.File file = new java.io.File("history.txt");
                 Scanner fileReader = new Scanner(file);
                   while (fileReader.hasNextLine()) {
                         String line = fileReader.nextLine();
                        if (!line.contains(",")) continue;
                         String[] parts = line.split(",");
                        if (parts.length < 2) continue;
                         String category = parts[0].trim();
                             if(category.isEmpty()) continue;
                       double amount = Double.parseDouble(parts[1]);
                          if(category.isEmpty()) continue;    // skip empty labels
                        
                totals.put(category,
                totals.getOrDefault(category, 0.0) + amount);
                }
 
                 fileReader.close();

            System.out.println("\n--- All Category Totals ---");
            for (String key : totals.keySet()) {
            System.out.println(key + " : " + totals.get(key));
            }

                } catch (Exception e) {
                System.out.println("Error reading history.");
            }
        break;
        }

        case 4: {
                System.out.println("Returning to main menu...");
                break;
            }

            default:
                System.out.println("Invalid choice");
    
            }
        }while(histChoice != 4);
        break;//case 3 of main
        }
    //------------------------------------------------------------------
    case 4:
        System.out.println("Exiting...");
        break;

    default:
        System.out.println("Invalid choice");
         }
        }while (choice != 4);      
    }
}
         
       
        
         
