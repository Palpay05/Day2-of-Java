public class BreakContinue {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        int i = 1;
        for(i= 1;i<=10;i++){
            if(i==4){
                break;
            }
            System.out.println("Hello"+ i);
        }
    }
}
//Break exits the loop when the condition is met.
//Continue skips that iteration when the condition is met.