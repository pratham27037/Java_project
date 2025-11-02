package Gib.PracticeStream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;


public class practice {
    public static List<Integer> numbers = Arrays.asList(100, 15, 20, 25, 30, 35, 40, 45, 50, 50, 30);
    public static List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eva", "Alice", "Frank");
    public static List<Character> chars = Arrays.asList('a', 'b', 'c', 'a', 'd', 'e', 'b', 'f');


    public static void main(String[] args) {
//        //1.Filter even numbers → Get only even numbers.
//        List<Integer> num1 = numbers.stream().filter(x -> x%2==0).toList();
//        System.out.println(num1);
//
//        //2.Filter numbers > 25 → Return numbers greater than 25.
//        List<Integer> num2 = numbers.stream().filter(x -> x>25).toList();
//        System.out.println(num2);
//
//        //3.Square each number → Convert list to squares
//        List<Integer> num3 = numbers.stream().map(x->x*x).toList();
//        System.out.println(num3);
//
//        //4.Sort ascending & descending → Sort list both ways.
//        List<Integer> num4 = numbers.stream().sorted().toList();
//        System.out.println(num4);
//
//        List<Integer> num5 = numbers.stream().sorted(Comparator.reverseOrder()).toList();
//        System.out.println(num5);
//
//        //5. Find max and min number → Use max() and min().
//        Optional<Integer> maxNum = numbers.stream().max(Comparator.naturalOrder());
//        System.out.println(maxNum);
//
//        Optional<Integer> minNum = numbers.stream().min(Comparator.naturalOrder());
//        System.out.println(minNum);
//
//        //6. Sum of all numbers → Use reduce() or Collectors.summingInt().
//        int sum  = numbers.stream().reduce(0,Integer::sum);
//        System.out.println(sum);
//
//        int sumOfNumbers = numbers.stream().collect(Collectors.summingInt(Integer::intValue));
//        System.out.println(sumOfNumbers);
//
//        //7. Count numbers greater than 30 → Use count().
//        int cnt = (int) numbers.stream().filter(x -> x > 30).count();
//        System.out.println(cnt);
//
//        //8. Remove duplicates → Apply distinct().
//        List<Integer> num6 = numbers.stream().distinct().toList();
//        System.out.println(num6);
//
//        //9. Multiply all numbers together → Use reduce() for product.
//        long mul = numbers.stream().mapToLong(x->x).reduce(1,(a,b)->a*b);
//        System.out.println(mul);
//
//        Optional<Integer> sencond = numbers.stream()
//                .sorted(Comparator.reverseOrder()) // Sort in descending order
//                .skip(1)                          // Skip the first element (the largest)
//                .findFirst();
//        System.out.println(sencond);

        //1.Convert all names to uppercase → Use map(String::toUpperCase).
        List<String> names1= names.stream().map(String::toUpperCase).toList();
        System.out.println(names1);

        //2.Filter names starting with "A" → Use filter().
        List<String> names2 = names.stream().filter(x -> x.startsWith("A")).toList();
        System.out.println(names2);

        List<String> names3 = names.stream().sorted(Comparator.naturalOrder()).toList();
        System.out.println(names3);

        //4.Sort names by length → Use custom comparator.
        List<String> names4 = names.stream()
                .sorted(Comparator.comparingInt(String::length))
                .toList();
        System.out.println(names4);

        //5.Count how many times "Alice" appears → Use filter().count().
        int cntOfAlice = (int) names.stream().filter(x -> x.equalsIgnoreCase("Alice")).count();
        System.out.println(cntOfAlice);

    }
}
