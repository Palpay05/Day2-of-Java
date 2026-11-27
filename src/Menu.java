import java.util.*;
public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                For Addition type '1'
                For Subtraction type '2' 
                For Multiplication type '3'
                FOr Division Type '4'
                Enter ittt:  
                """);
        int op = sc.nextInt();
        System.out.println("Enter the numbers one by one : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        switch (op){
            case 1 :
                System.out.println("Addition : "+(a+b));
                break;
            case 2 :
                System.out.println("Sub : "+(a-b));
                break;
            case 3 :
                System.out.println("Multiplication : "+(a*b));
                break;
            case 4 :
                System.out.println("Division : "+(a/b));
                break;
            default:
                System.out.println("Enter a valid operation.");
        }

    }
}