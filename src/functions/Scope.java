package functions;

public class Scope {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        {

            //           int a = 78; already initialised outside the block in the same method, hence you cannot initialize again
            a = 20; //But you can change the value reassign the original ref variable to some other value
            int c = 99; // values initialised in this block, will remain in block

        }

        //System.out.println(c); cannot use outside the block
    }
        static void random(int marks) {
            int num = 67;
            System.out.println(num);
            System.out.println(marks);

        }
}
