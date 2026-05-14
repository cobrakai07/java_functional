import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.function.*;

@FunctionalInterface
interface Test {

    public int op(int a, int b);

    default Test andThen(Test next) {
        return (a, b) -> next.op(this.op(a, b), b);
    }
}

interface MakeDog{
     Dog create(String name);
}

class Dog{
    String name;
    public Dog(String name){
        this.name = name;
    }
    public String hasName(){
        return this.name;
    }
}

class Codechef
{
    public static Test getFun(int i) {
        return switch (i) {
            case 1 -> (a, b) -> a + b;
            case 2 -> (a, b) -> a - b;
            case 3 -> (a, b) -> a * b;
            case 4 -> (a, b) -> a / b;
            default -> (a, b) -> -1;
        };
    }
    public static void main(String[] args) throws java.lang.Exception
    {
        Test add = getFun(2);
        Consumer<Integer> print = System.out::println;
        print.accept(add.op(4, 95));
        
        // MakeDog makeDog = (a)->new Dog(a);
        MakeDog makeDog = Dog::new;
        System.out.println(makeDog.create("tom").hasName());
        
        // your code goes here

    }
}