import java.util.*;
public class VowelsCons {
    public static void main(String[] args) {
        String w = "TheBatman";
        int a= 0;
        for(int i =1; i<=w.length();i++) {
            if (w.contains("a")) {
                a++;
            }
        }System.out.println(a);
    }
}