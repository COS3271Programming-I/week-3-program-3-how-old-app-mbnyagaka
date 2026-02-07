import java.util.Scanner;

public class HowOldapp {

    static Scanner userinput = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("How old are you? ");
        String s = userinput.nextLine();

        int age = Integer.parseInt(s);
        int futureAge = age + 5;

        System.out.println("In 5 years you will be " + futureAge + " years old.");

        boolean isTeenager = (age >= 13) && (age <= 19);
        System.out.println("It is " + isTeenager + " that you are a teenager");

        System.out.println("I am such a smart computer.");
    }
}
