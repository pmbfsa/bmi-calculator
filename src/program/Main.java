package program;

import javax.swing.JOptionPane;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double height = Double.parseDouble(JOptionPane.showInputDialog(null, "Type your height (m):", "BMI Calculator", JOptionPane.QUESTION_MESSAGE));
        double weight = Double.parseDouble(JOptionPane.showInputDialog(null, "Type your weight (kg):", "BMI Calculator", JOptionPane.QUESTION_MESSAGE));

        double bmi = weight / (height * height);

        String message = String.format("Your BMI is \"%.2f\" and the classification is \"%s\"", bmi, getClassification(bmi));

        JOptionPane.showMessageDialog(null, message, "BMI Calculator", JOptionPane.INFORMATION_MESSAGE);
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
