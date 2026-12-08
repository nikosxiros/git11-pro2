package gr.aueb.cf.ch2;

public class Main {


    public static void main(String[] args) {
         int a=6;
         int b=4;
         int sum=add(a,b);
         int subtraction=sub(a,b);
         System.out.println(sum);
         System.out.println(subtraction);

    }

    public static int add(int a, int b){
        return a+b;
    }

    public static int sub(int a, int b){
        return a-b;
    }
}
