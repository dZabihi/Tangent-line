import java.util.Scanner;

public class Main {
    public static double function(double x) {
        return x * x;
    }
        public static double slope ( double x){
            return 2 * x;
        }
        public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Our function is: y = x²");
            System.out.print("Display value for time interval -6 to 6? ");
            String answer = scanner.nextLine();

            if (answer.equals("yes")){
                System.out.println("x\t f(x)\tslope");

                for (int x = -6; x <= 6; x++){
                    System.out.println(x + "  " + function(x) + "  " + slope(x));
                }
            } else {
                System.out.println("Program ended.");
            }
            scanner.close();
        }
    }
