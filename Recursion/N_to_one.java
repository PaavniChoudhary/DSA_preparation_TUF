package Recursion;
import java.util.Scanner;
public class N_to_one {
    public static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter N");
        int n=sc.nextInt();
        recursive_N_to_1(n);
    }
    static void recursive_N_to_1(int n){
        if(n==0){
            return;
        }
        System.out.println(n+" ");
        recursive_N_to_1(n-1);
    }
}
