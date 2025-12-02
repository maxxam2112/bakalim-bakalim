import java.util.Scanner;

public class ifmif2 {
    public static void main(String[] args){
        //System.out.println(Math.PI);
        //System.out.println(Math.E);
        //double result;
        //result = Math.pow(2, 3);
        //result = Math.abs(-5);
        //result = Math.sqrt(23);
        //result = Math.round(23.4);
        //result = Math.ceil(23.2);
        //result = Math.floor(23.99999);
        //result = Math.max(123, 234);
        //result = Math.min(234, 2456);

        //HYPOTENUSE c = Math.sqrt(a.a + b.b)
        Scanner scanner = new Scanner(System.in);
        double a;
        double b;
        double c;

        System.out.print("Enter the lenght of the side a: ");
        a = scanner.nextDouble();
        System.out.print("Enter the lenght of the side b: ");
        b = scanner.nextDouble();

        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b,2));
        System.out.print("Your hypotenuse is : " + c + "cm");




    }
}
