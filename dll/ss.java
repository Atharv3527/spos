import java.io.*;
import java.util.*;
class ss{
    static{
        System.loadLibrary("ss1");

    }
    private native int add1(int a,int b);
    private native int sub1(int a,int b);
    private native int mult1(int a,int b);
    private native int div1(int a,int b);
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a,b,ch;
        System.out.println("\n Enter value of a :");
        a=sc.nextInt();
        System.out.println("\n Enter value of b :");
        b=sc.nextInt();
        do { 
            System.out.println("\n ENTER YOUR CHOICE :");
            ch=sc.nextInt();
            switch(ch){
                case 1 : new ss().add1(a, b);
                break;
                case 2 : new ss().sub1(a, b);
                break;
                case 3 : new ss().mult1(a, b);
                break;
                case 4 : new ss().div1(a, b);
                break;
                default:System.out.println("Your choice is wrong.");
            }
        }
             while(ch<5);
        }
}
