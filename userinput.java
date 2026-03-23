import java.util.Scanner;
public class userinput {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter your name");
        String name= scanner.nextLine();
        System.out.println("enter your age");
        int age= scanner.nextInt();
        System.out.println("whats your gpa?");
        double gpa= scanner.nextDouble();
        System.out.println("do you like pizza? (true/false)");
        boolean isPizza= scanner.nextBoolean();
        System.out.println("hello " + name);
        System.out.println("my age is " + age);
        System.out.println("my gpa is " +gpa);
        System.out.println("does she like pizza? " +isPizza);
        scanner.close();
    }
}

