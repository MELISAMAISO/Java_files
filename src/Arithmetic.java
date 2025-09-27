//java program to show Arithmetic operations
public class Arithmetic{
    public static void main(String[] args)
    {
// declare variables
        int a=12,b=5;
        //addition operator
        System.out.println("a+b="+(a+b));

        //subtraction operator
        System.out.println("a-b="+(a-b));

        //multiplication operator
        System.out.println("a*b="+(a*b));

        //division operator
        /*The / is always the division operator.
        * if we use integers the resultant will be an integer and if we use the floating
        * point the resultant will have a floating point for example
        * 9/2=4, 9.0/2=4.5, 9/2.0=4.5 9.0/2.0=4.5*/
        System.out.println("a/b="+(a/b));

        //modula operator
        /*modulo operator computes the remainder for example 7/4= 3
        * it will give 3 as the answer*/
        System.out.println("a%b="+(a%b));


    }
}
