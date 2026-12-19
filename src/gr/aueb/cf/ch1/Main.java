package gr.aueb.cf.ch1;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello World");

        // Javascript
        System.out.println("Welcome to Javascript Programming.");
        System.out.println("Join us and learn Java Programming.");
        System.out.println("I'm the best Programmer.");
    }

    public static int add (int a, int b){
        return a+b;
    }
    public static int sub (int a, int b){
        return a-b;
    }

    public static int multiply (int a, int b){
        return a*b;
    }
    
    public static int mod(int a, int b) {
        if (b == 0) return 0;
        return a % b;
    }
}
