//import java.awt.*;
import Bounds.Audi;
import Bounds.Bmw;
import Bounds.Box;
import Bounds.Car;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // T -Type
        // E - Element
        // K - Key
        // V - Value
        // R - Return

//        Container<String> container = new Container<>();
//        container.setCargo("Salam Istanbul");
//
//        Container<Integer> container2 = new Container<>();
//        container2.setCargo(2);
//
//        Container<Person> container3 = new Container<>();
//        container3.setCargo(new Person("Malik",23));
//        System.out.println(container3.getCargo().getName());

//        Person person = new Person("Malik",23);
//       Container.transport("Fizuli"); // Row tipinde yaranir !!!
//       Container.<String>transport("Anar"); // Metodun qarsisinda tipi bildirdiyime gore <T> hemin tipden yaranir !!!

//        Supplier<Integer> numSupplier = new Supplier() {
//            @Override
//            public Integer get() {
//               Random random = new Random();
//                return random.nextInt();
//            }
//        };
//
//        Supplier<String> stringSupplier2 = new Supplier() {
//            @Override
//            public Object get() {
//                return "Malik";
//            }
//        };

//        Supplier[] suppliers = {numSupplier, stringSupplier2};
//
//        for (Supplier s : suppliers) {
//            System.out.println(s.get());
//        }


//        Supplier<Car> carSupplier = new Supplier() {
//            @Override
//            public Object get() {
//                Car car = new Car("BMW", 13500d);
//                return car.getName()  + " / " + car.getPrice();
//            }
//        };
//
//        Supplier<Cat> catSupplier = new Supplier() {
//            @Override
//            public Object get() {
//                Cat cat = new Cat("Meow", 2500d);
//                return cat.getName() + " / " + cat.getPrice();
//            }
//        };
//
//        Supplier<Food> foodSupplier = new Supplier() {
//            @Override
//            public Object get() {
//                Food lemon = new Food("Lemon", 2.5d);
//                return lemon.getName() + " / " + lemon.getPrice();
//            }
//        };
//
//        Supplier[] suppliers = new Supplier[]{carSupplier, catSupplier, foodSupplier};
//
//        for(Supplier supplier : suppliers) {
//            System.out.println(supplier.get());
//        }


        Box<Car> box = new Box<>();
        Audi audi = new Audi();
        box.value = audi;
        Box<Car> box2 = new Box<>();
        Bmw bmw = new Bmw();
        box2.value = bmw;

        printBox(box);
       printBox(box2);

   }

   //Box<? extends Car> -> Yeni Car ve Car-in SubClass-lari qebul edile biler !
   public static void printBox(Box<? extends  Car> box){
        box.value.print();
    }

    //Box<? super Car> -> Yeni Car ve Car-in ParentClass-lari qebul edile biler !
//    public static void print(Box<? super Car> box){
//       // box.value.print(); error
//    }

//    public static void printUnBounded(Box<?> box){
//        if(box instanceof Box){
//            if(box.value instanceof Car){
//                box.value.print();
//            }
//        }
//    }


}