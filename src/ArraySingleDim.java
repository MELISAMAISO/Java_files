import java.util.Scanner;

//Java program to read and write array program
public class ArraySingleDim {
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);

        System.out.println("Enter the array length");
        int len=scan.nextInt();
        int arr[]=new int[len];
        System.out.println("Enter the array elements ");
        for(int i=0;i<len;i++){
            arr[i]=scan.nextInt();
        }
        System.out.println("\n array elements are:");
        for (int i=0;i<len;i++){
            System.out.println(arr[i]);
        }
    }
}