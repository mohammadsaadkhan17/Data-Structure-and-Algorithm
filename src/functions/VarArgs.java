package functions;

import java.util.Arrays;

public class VarArgs {

    public static void main(String[] args) {

        fun(2,4,5,6,7,8);
        multiple(1, 2,"Kunal","Rahul");
    }

    static void multiple(int a, int b, String...c){
        System.out.println(a+" "+b+" "+Arrays.toString(c));
    }
    static void fun(int ...a){
        System.out.println(Arrays.toString(a));
    }
}
