public class Grade {
    public static void main(String[] args) {
        int grade = 69;
        if( grade< 35){
            System.out.println("KT hai bhai.");
        } else if (grade <60) {
            System.out.println("Grade D");
        }else if (grade < 75) {
            System.out.println("Grade C");
        }else if ( grade <85) {
            System.out.println("Grade B");
        }else if (grade < 100) {
            System.out.println("Grade A");
        }else{
            System.out.println("Kam Padha Karo Zara");
        }
    }
}