import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        boolean open = true;
        double num = 0.0 , n = 0 ,thbaht = 0;
        int choice = 0 , convert = 0,sum = 0;
        String currency = "";
        Scanner input = new Scanner(System.in);
        while (open) {
            System.out.println("Welcome to the Thai Currency Exchange Booth !\n" +
                    "You can convert Thai Baht (THB) to USD, JYP, EUR and CNY.");
            System.out.println("Pleas enter the amount in THB to convert : ");
            num = input.nextDouble();
            if(num != 0){ thbaht = num;sum +=num;}
            if(num == 0){
                System.out.println("Transaction Summary :"+
                        "\nTotal conversion : "+ convert+
                        "\nTotal Thai Baht exchanged : "+ sum + " THB");
                break;
            }convert ++;
            while (choice == 0) {
                System.out.println("Select a currency to convert to : " +
                        "\n1. USD \n2. JYP \n3. EUR \n4. CNY \nYour choice : ");
                choice = input.nextInt();
                if (!((choice >= 1) && (choice <= 4))) { choice = 0;}
                switch (choice) {
                    case 1:
                        n = num / 32.0;
                        currency = " USD";
                        break;
                    case 2:
                        n = num / 0.28;
                        currency = " JYP";
                        break;
                    case 3:
                        n = num / 38.0;
                        currency = " EUR";
                        break;
                    case 4:
                        n = num / 4.6;
                        currency = " CNY";
                        break;
                }
                System.out.println("You entered : "+thbaht +" THB");
                System.out.println("That equals : "+ n +currency);
            }choice = 0;
        }
    }
}