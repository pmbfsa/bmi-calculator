package program;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        System.out.println("BMI Calculator");

        System.out.print("Type your height (m): ");
        double height = sc.nextDouble();

        System.out.print("Type your weight (kg): ");
        double weight = sc.nextDouble();

        double bmi = weight / (height * height);

        String classification = getClassification(bmi);

        System.out.printf("Your BMI is %.2f and the classification is \"%s\"\n", bmi, classification);

        sc.close();
    }

    private static String getClassification(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 24.9) {
            return "Ideal body weight (Congratulations!)";
        } else if (bmi < 29.9) {
            return "Warning! You are overweight";
        } else if (bmi < 34.9) {
            return "Obesity";
        } else if (bmi < 39.9) {
            return "Severe obesity";
        } else {
            return "Morbid obesity";
        }
    }
}
