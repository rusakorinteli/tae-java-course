/* @author <Rusa Korinteli> */

package homework7;

public class Car extends Vehicle{
    public Car(String brand){
        super(brand);
    }
    @Override
    public void start(){
        System.out.println(brand + " engine startes");
    }

    public static void main(String[] args) {
        Car car = new Car("Toyota");
        car.start();

        Bike bike = new Bike("Trek");
        bike.stop();
    }
}
