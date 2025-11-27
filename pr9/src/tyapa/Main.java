package tyapa;

public class Main {
    public static void main(String[] args) {
        Circle[] circleArray = new Circle[5];

        for (int i = 0; i < circleArray.length; i++) {
            circleArray[i] = new Circle(Math.random() * 100);
            System.out.println("Создан Круг " + i + " с радиусом: " + circleArray[i].getRadius());
        }
        Circle maxAreaCircle = circleArray[0];

        for (int i = 1; i < circleArray.length; i++) {
            if (circleArray[i].getArea() > maxAreaCircle.getArea()) {
                maxAreaCircle = circleArray[i];
            }
        }

        System.out.println("\n--- Результат ---");
        System.out.println("Круг с самой большой площадью имеет:");
        System.out.println("Радиус: " + maxAreaCircle.getRadius());
        System.out.println("Площадь: " + maxAreaCircle.getArea());
    }
}