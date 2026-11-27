//WAP to check if the number is even or odd.
import java.util.*;
public class Conditional{
    public static void main(String[] args) {
        System.out.println("Enter a Number :");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println("The number is an Even number");
        }else{
            System.out.println("The number is an Odd number");
        }
    }
}

//Scanner sc = new Scanner(System.in);
//WAP to print days based on numbers from 1 to 7;