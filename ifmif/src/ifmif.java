import  java.util.Random;

public class ifmif {
    public static void main(String[] args){
        Random random = new Random();
        int number1;
        int number2;
        int number3;
        number1 = random.nextInt(100);
        number2 = random.nextInt(100);
        number3 = random.nextInt(100);
        System.out.println("Your first number is: " + number1);
        System.out.println("Your second number is: " + number2);
        System.out.println("Your third number is: " + number3);
        int total = number1 + number2 + number3;
        System.out.println("Your total is: " + total);



    }
}
