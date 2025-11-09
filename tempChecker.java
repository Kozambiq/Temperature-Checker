import java.util.InputMismatchException;
import java.util.Scanner;

public class tempChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        double[] temperatures = new double[days.length];
        double tempInput;
        double tempSum = 0;

        for(int i = 0; i < days.length; i++){
            try {
                System.out.print("What was the temperature on " + days[i] + " (celsius): ");
                tempInput = scanner.nextDouble();
                tempSum += tempInput;
                temperatures[i] = tempInput;
            } catch (InputMismatchException e) {
                System.out.println("Invalid temperature input!\n");
                i--;
                scanner.nextLine();
            }
        }

        System.out.println("\nSummary: ");
        for(int i = 0; i < days.length; i++){
            System.out.printf("%s - %.2fc \n", days[i], temperatures[i]);
        }

        System.out.printf("\nThe average temperature this week is %.2fc \n", (tempSum / days.length));

        String hottestDay = days[0];
        double highestTemp = temperatures[0];
        for(int i = 0; i < days.length; i++){
            if(temperatures[i] > highestTemp){
                highestTemp = temperatures[i];
                hottestDay = days[i];
            }
        }

        System.out.printf("The highest temperature was on %s with %.2fc\n", hottestDay, highestTemp);

        String coldestDay = days[0];
        double lowestTemp = temperatures[0];
        for(int i = 0; i < days.length; i++){
            if(temperatures[i] < lowestTemp){
                lowestTemp = temperatures[i];
                coldestDay = days[i];
            }
        }

        System.out.printf("The coldest temperature was on %s with %.2fc", coldestDay, lowestTemp);

        scanner.close();
    }
}
