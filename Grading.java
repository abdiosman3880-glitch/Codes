//control structures
import java.util.Scanner;

public class Grading {
    public static void main(String[] args)
    {
        int marks;
        Scanner sc = new Scanner(System.in);
        marks = sc.nextInt();
        if(marks >= 80)
        {
            System.out.println("A");
        }
        else if (marks >= 60 && marks <= 79)
        {
            System.out.println("B");
        }
        else if (marks >= 50 && marks <= 59)
        {
            System.out.println("C");
        }
        else if (marks >= 40 && marks <= 49)
        {
            System.out.println("D");
        }
        else
        {
            System.out.println("F");
        }
    }
}
