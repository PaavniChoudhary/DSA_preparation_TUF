package Recursion;
import java.util.Scanner;
public class one_to_N {
    public static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter N");
        int n=sc.nextInt();
        recursive_1_to_N(n);
    }
    static void recursive_1_to_N(int n){
        if(n==0){
            return;
        }
        recursive_1_to_N(n-1);
        System.out.println(n+" ");
    }
}
