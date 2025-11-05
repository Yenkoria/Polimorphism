public class Square implements Main.Shape {
    int sideLength;
    public Square(int sideLenght) {
        this.sideLength = sideLenght;
    }
    public double getArea(){
        return sideLength * sideLength;

    }



}
