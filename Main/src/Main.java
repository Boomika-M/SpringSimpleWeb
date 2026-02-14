abstract class Vehicle{
    String brand;

    Vehicle(String brand){
        this.brand=brand;
    }

    void fuel(){
        System.out.println("Fuel is important");
    }

    final void show(){
        System.out.println("Brand: "+brand);
    }

    abstract void start();
    abstract void stop();
}
class Car extends Vehicle {
    Car(String brand){
        super(brand);
    }
    public void start(){
        System.out.println("Car started");
    }
    public void stop(){
        System.out.println("Car stops");
    }
}
class Bike extends Vehicle{
    Bike(String brand){
        super(brand);
    }
    public void start(){
        System.out.println("Bike started");
    }
    public void stop(){
        System.out.println("Bike stops");
    }
    void power(){
        System.out.println("power method in bike class");
    }
}

class Main{
    public static void main(String args[]){
        Vehicle car=new Car("BMW");
        Vehicle bike =new Bike("Enfield");
        car.start();
        car.stop();
        bike.start();
        bike.stop();
        bike.show();
        car.show();
        Bike b=(Bike)bike;
        b.power();
    }
}
