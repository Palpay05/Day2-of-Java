import java.util.*;
public class Integer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : -");

        double num = sc.nextDouble();
        if(num>0){
            System.out.println("The number is Positive.");
        } else if (num<0) {
            System.out.println("The number is Negative.");
        }else{
            System.out.println("The number is Zero.");
        }
    }
}