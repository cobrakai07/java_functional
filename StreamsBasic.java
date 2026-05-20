import java.util.*;
import java.lang.*;
import java.io.*;

interface MyInterface {
    Dog create();
}


class Dog {

    Dog() {
        System.out.println("Object created");
    }
    static int add(int x, int y) {
        System.out.println(x + y);
        return x + y;
    }

    String name() {
        System.out.println("Dog is unnamed");
        return "Unnamed";
    }


}
public class StreamsBasic
{
    public static void main(String[] args) throws java.lang.Exception
    {
        MyInterface myInt = Dog::new;
        myInt.create();

        List < String > list = new ArrayList < > (List.of("ll", "", "Deepak"));

        List < Integer > l = list.stream().map(String::length).toList();

        List < String > l1 = list.stream().filter(x -> x.length() > 0).filter(x -> x.charAt(0) == 'D').toList();
        System.out.println(l1);
        
        List<Integer> listNum = List.of(1,3,4,0,3,2,7);
        int max = listNum.stream().max((a,b)->Integer.compare(a,b)).get();
        List<Integer> squareList = listNum.stream().map(x->x*x).sorted().toList();
        List<Integer> evenList = listNum.stream().filter(x-> x%2==0).sorted().toList();
        int sum = listNum.stream().reduce(0,(a,b)->a+b);
        List<Integer> distinctList = listNum.stream().distinct().toList();
        
        System.out.println(sum);
        System.out.println(distinctList);

    }
}