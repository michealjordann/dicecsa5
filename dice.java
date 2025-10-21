import java.util.Scanner;

public class dice
{
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       System.out.print("Type in \"roll\" to roll the dice ");
       String input = sc.nextLine();
       if (input == "roll")
       {
        System.out.println("yes");
       }
       else
       {
        System.out.println("wrong input");
       }

    }
}
