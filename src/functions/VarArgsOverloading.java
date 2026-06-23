package functions;

import java.util.Arrays;

public class VarArgsOverloading {

    public static void main(String[] args) {
        fun(1,4,2,5);
        fun("A","B","C");
    }

    static void fun(int ...a){
        System.out.println(Arrays.toString(a));
    }

    static void fun(String ...b){
        System.out.println(Arrays.toString(b));
    }
}
