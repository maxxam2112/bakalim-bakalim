public class ifmif3 {
    public static void main(String[] args){

        // printf() = is a method used to format output

        // %[flags] [width] [.precision] [specifier-character]

        String name = "Spongebob";
        char firstLetter = 'S';
        int age = 30;
        double height = 60.5;
        String name1 = "employed";
        System.out.printf("Hello %s\n", name);
        System.out.printf("Your first letter is %c\n", firstLetter);
        System.out.printf("Your age is %d\n", age);
        System.out.printf("You are %f cm tall\n", height);
        System.out.printf("You are %s\n", name1);

    }
}
