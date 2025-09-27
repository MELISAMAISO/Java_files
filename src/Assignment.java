//java program to show assignment operators
public class Assignment{
    public static void main(String[]args)
    {
        //create variables
        int a=4;
        int age;

        //assign values using =
        age=a;
        System.out.println("age using = :" +age);

        //assign value using =+
        age+=a;
        System.out.println("age using =+ :" +age);

        //assign value using =*
        age*=a;
        System.out.println("age using =* :" +age);
    }
}
