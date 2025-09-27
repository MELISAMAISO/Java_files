//Java program to show how Instance_variable work
public class Instance_variable {
    //declaring the instance variable
    public int age;
    void bscit()
    {
        age=25;
        System.out.println("Age="+age);
    }
    public static void main(String[]args)
    {
        Instance_variable age = new Instance_variable();
        age.bscit();
    }

}
