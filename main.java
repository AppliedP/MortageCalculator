import java.util.Scanner;

public class main {
    public static void main(String []args) {

        double salary = 0;
        final int monthsInYear = 12;
        final double maxMortagePercent = 0.375;
        double maxMortagePayment = 0;
        final double maxHomeCosDiv = 8.7;
        final int maxHomeCostMult = 1000;
        double maxHomeCost = 0;
        final double closingPercent = 0.09;
        double downPaymentClosing = 0;
        double monthlyIncome = 0;
        final double savingPercent = 0.2;
        double monthlySavings = 0;
        double monthsToSave = 0;
        boolean running = true;
        int input;

        Scanner keyboard = new Scanner(System.in);

        while (running) {

        monthlyIncome = (salary / monthsInYear);
        maxMortagePayment = (monthlyIncome * maxMortagePercent);
        maxHomeCost = (maxMortagePayment / maxHomeCosDiv) * maxHomeCostMult;
        downPaymentClosing = (maxHomeCost * closingPercent);
        monthlySavings = (monthlyIncome * savingPercent);
        monthsToSave = (downPaymentClosing / monthlySavings); 

        System.out.printf("""
        ===========================================
                     Mortage Calc V1.0
        ===========================================
        | Salary: $%,.2f                            
        | Monthly Income: $%,.2f                    
        | Reccomended Mortage Payments: $%,.2f      
        | Reccomended Max Home Cost: $%,.2f        
        | Reccomended Down Payment: $%,.2f         
        | Reccomended Monthly Savings: $%,.2f       
        | Months To Save: %,.2f                    
        ===========================================
        | To modify income, press 1.              |
        | To close calculator, press 2.           |
        ===========================================\n""", salary, monthlyIncome, maxMortagePayment, maxHomeCost, downPaymentClosing, monthlySavings, monthsToSave);
        input = keyboard.nextInt();

        if (input == 1) {
            System.out.println("How much do you make per year?");
            salary = keyboard.nextDouble();
        }
        else if (input == 2) {
            running = false;
        }
        
        }
    }
}