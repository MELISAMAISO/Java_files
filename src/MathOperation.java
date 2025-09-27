//Java program to show the calculation of area and volumes of different shapes
public class MathOperation{
    //calculate the area of a circle given its radius
    public static double areaOfCircle(double radius)
    {
        return Math.PI*radius*radius;
    }
    //calculate the area of a rectangle given its width and length
    public static double areaOfRectangle(double length,double width){
        return length*width;
    }
    //calculate the area of a triangle given its base and height
    public static double areaOfTriangle(double base,double height){
        return 0.5*base*height;
    }


    //calculating the volume of a cube given the length of its sides
    public static double volumeOfCube(double side){
        return side*side*side;
    }
    //calculating the volume of a cylinder given its radius and height
    public static double volumeOfCylinder(double radius,double height){
        return Math.PI*radius*radius*height;
    }

    public static void main(String[] args)
    {
        //create a variable for the radius of the circle
        double circleRadius=7.5;
        //create variables for length and width of the rectangle
        double rectangleLength=7.0;
        double rectangleWidth=5.0;
        //create variables for the base and height
        double triangleBase=4.0;
        double triangleHeight=5.0;

        System.out.println("The radius of the circle is "+circleRadius);
        System.out.println("The area of the circle is "+areaOfCircle(circleRadius));

        System.out.println("The length of the rectangle is "+rectangleLength+" and the width is "
        +rectangleWidth);
        System.out.println("The area of the rectangle is "+areaOfRectangle(rectangleLength,rectangleWidth));

        System.out.println("The base of the triangle is "+triangleBase+" and the height of the triangle is "
        +triangleHeight);
        System.out.println("The area of te triangle is "+areaOfTriangle(triangleBase,triangleHeight));


        //create variable for the sides of the cube
        double cubeSide=5.0;
        //create variables for the volume of a cylinder
        double cylinderRadius=7.0;
        double cylinderHeight=3.0;

        System.out.println("The sides of the cube is "+cubeSide+" and the volume is "+volumeOfCube(cubeSide));
        System.out.println("The radius of the cylinder is "+cylinderRadius+" and the height is "+cylinderHeight+
                ". The volume is "+volumeOfCylinder(cylinderRadius,cylinderHeight));

    }
}
