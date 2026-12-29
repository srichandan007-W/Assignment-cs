public class Q_08 {
    public static void main(String[] args) {
        double radius = 7.0;
        double circlePerimeter = 2.0*Math.PI*radius;
        double circleArea = radius*circlePerimeter/2.0;
        double ballArea = 4.0*circleArea;
        double ballVolume = ballArea*radius/3.0;
        System.out.println("Radius = "+radius);
        System.out.println("Perimeter of the circle = "+circleArea);
        System.out.println("Area of the circle = "+ballArea);
        System.out.println("Surface area of the sphere"+ballArea);
        System.out.println("Volume of the sphere = "+ballVolume);
    }
}
