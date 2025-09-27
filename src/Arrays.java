//Java program to illustrate how to declare,instantiate,initialize and transverse an array.
public class Arrays {
    public static void main(String[]args){

        //declaration and instantiation
        int a[] =new int[5];
        //initialization
        a[0]=10;
        a[1]=20;
        a[2]=30;
        a[3]=40;
        a[4]=50;

        //traversing array
        for (int i=0;i<5;i++)

            System.out.println(a[i]);
    }
}
