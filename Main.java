package Question5;

public class Main {
    public static void main(String[] args) {
        Calculator myCalc = new Calculator();


        int part1 = myCalc.multiply(3, 4);
        int part2 = myCalc.multiply(5, 7);
        int sum1 = myCalc.add(part1, part2);
        int result1 = myCalc.square(sum1);

        System.out.println("Result of (3 * 4 + 5 * 7)^2 is: " + result1);


        int sumA = myCalc.add(4, 7);
        int sumB = myCalc.add(8, 3);
        int sqA = myCalc.square(sumA);
        int sqB = myCalc.square(sumB);
        int result2 = myCalc.add(sqA, sqB);

        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 is: " + result2);
    }
}