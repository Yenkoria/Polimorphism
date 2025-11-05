public class Main {
    public static void main(String[] args) {
        Shape[] figures = {
                new Square(3),
                new Circle(3),
                new Triangle(2, 5),
        };
        for (var figure : figures) {
            System.out.println("An area of a figure is: " + figure.getArea());


        }
        System.out.println("The sum of all areas is: "
                + getSumOfAreas(figures));
    }
    public static double getSumOfAreas(Shape[] figures){
        double sum = 0;
          for (var figure : figures) {

                sum += figure.getArea();


          }
            return sum;
    }

    public interface Shape {

            double getArea();

    }
}


