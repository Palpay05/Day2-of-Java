public class Pattern2 {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        int a = 3;
        int b = 3;
        int z,m;
        for(z = 1; z<=a; z++){
            for(m=1;m<=b;m++){
                if(z==1 && m==3){break;}
                if(z==3 && m==3){break;}
                System.out.print("*");
            }
            System.out.println();
        }
    }
}