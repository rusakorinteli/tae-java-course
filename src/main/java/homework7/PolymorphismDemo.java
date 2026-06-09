/* @author <Rusa Korinteli> */

package homework7;

public class PolymorphismDemo {
    public static void main(String[] args) {
        Animal[] animals = {
                new Dog("Rex"),
                new Cat("Mia"),
                new Dog("Buddy"),
                new Cat("Luna")
        };

        for (Animal animal : animals){
            System.out.print(animal.name + " ");

            if (animal instanceof Dog){
                System.out.print("(Dog): ");
            } else if (animal instanceof Cat){
                System.out.print("(Cat): ");
            }

            animal.makeSound();
            animal.sleep();

        }
    }
}
