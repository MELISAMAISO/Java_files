public class Logical{
    public static void main(String[]args)
    {
        //&& operator(both operations should be true to return true)
        System.out.println((5>3)&&(8>5));//true
        System.out.println((3>5)&&(5<8));//false

        //|| operator(any of the operations should be true to return true)
        System.out.println((5<3)||(8>5));//true
        System.out.println((5>3)||(8<5));//true
        System.out.println((5<3)||(8<5));//false

        //! operator (true if the operation is false and vice versa)
        System.out.println(!(5==3));//true
        System.out.println(!(5>3));//false
    }
}
