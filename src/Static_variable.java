//Java program to demonstrate how static_variable work
public class Static_variable {
    public static int age;
    void bscit()
    {
       age=25;
       System.out.println("Age"+age);
    }
    public static void main(String[]args)
    {
      Static_variable age= new Static_variable();
      age.bscit();
    }


}
