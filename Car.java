public class Car {
    private String make;
    private String model;
    private int year;
    private String color;

    public Car(String make, String model, int year, String color) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
    }

    public String getmake() {
        return make;
    }

    public String setmake(String cheeseburngerwiththeextrafries) {
        this.make = cheeseburngerwiththeextrafries;
        return make;
    }

    public String getmodel() {
        return model;
    }

    public String setmodel(String cheeseburngerwiththeextrafries) {
        this.model = cheeseburngerwiththeextrafries;
        return model;
    }

    public static void main(String[] args) {
        Car c = new Car("Volkswagen", "Jetta", 300, "Green");
        System.out.print(c.getmodel());
    }
}