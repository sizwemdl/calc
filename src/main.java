import java.util.Scanner;

public class main {

    double currentAnswer = 0;

    public double add (double... numbers) {
        double answer = numbers[0];

        if (numbers.length == 1) {
            answer += currentAnswer;
        } else {
            for (int i = 1; i < numbers.length; i++) {
                answer += numbers[i];
            }
        }

        currentAnswer = answer;
        return answer;
    }

    /*
    num

    double answer = (numbers.length == 1) ? answer += currentAnswer :

     */
    public double subtract (double a, double b) {

}

public static void main(String[] args) {

}