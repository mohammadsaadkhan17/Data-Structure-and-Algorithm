package functions;

public class Overloading {
    public static void main(String[] args) {

        fun(45);
        fun("abc");
    }
    static void fun(int a){
        System.out.println("First");
        System.out.println(a);
    }
    static void fun(String name){
        System.out.println("Second");
        System.out.println(name);
    }
}
