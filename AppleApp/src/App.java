import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class App {
    public static void main(String[] args) throws Exception {
        List<Apple> apples = List.of(
            new Apple(Color.GREEN, 150),
            new Apple(Color.RED, 200),
            new Apple(Color.GREEN, 300),
            new Apple(Color.RED, 90),
            new Apple(Color.GREEN, 150),
            new Apple(Color.RED, 180),
            new Apple(Color.GREEN, 130),
            new Apple(Color.RED, 200)  
        );

        // List<Apple> greenApples = filterGreenApples(apples);
        // for(Apple apple : greenApples){
        //     System.out.println(apple.getColor());
        // }

        // List<Apple> applesFilteredByColor = filterApplesByColor(apples, Color.GREEN);
        // for(Apple apple : applesFilteredByColor){
        //     System.out.println(apple.getColor());
        // }

        // List<Apple> greenApples = filterApples(apples, new AppleGreenColorPredicate());
        // List<Apple> redApples = filterApples(apples, new AppleRedColorPredicate());
        // List<Apple> heavyApples = filterApples(apples, new AppleWeightPredicate());
        // List<Apple> lightApples = filterApples(apples, new AppleLightPredicate());

        ApplePredicateInterface redApple = (Apple a) -> a.getColor().equals(Color.RED);
        ApplePredicateInterface greenApple = (Apple a) -> a.getColor().equals(Color.GREEN);
        ApplePredicateInterface lightApple = (Apple a) -> a.getWeight() <= 150;
        ApplePredicateInterface heavyApple = (Apple a) -> a.getWeight() > 150;

        // List<Apple> greenApples = filterApples(apples, greenApple);
        // List<Apple> redApples = filterApples(apples, redApple);
        // List<Apple> heavyApples = filterApples(apples, heavyApple);
        // List<Apple> lightApples = filterApples(apples, lightApple);

        List<Apple> greenApples = filterApples(apples, (Apple a) -> a.getColor().equals(Color.GREEN));
        List<Apple> redApples = filterApples(apples, (Apple a) -> a.getColor().equals(Color.RED));
        List<Apple> heavyApples = filterApples(apples, (Apple a) -> a.getWeight() > 150);
        List<Apple> lightApples = filterApples(apples, (Apple a) -> a.getWeight() <= 150);

        for (Apple apple : lightApples) {
            System.out.println(apple.getWeight());
        }
    }

    public static List<Apple> filterGreenApples(List<Apple> apples){
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
            if(apple.getColor().equals(Color.GREEN)){
                result.add(apple);
            }
        }
        return result;
    }

    public static List<Apple> filterRedApples(List<Apple> apples){
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
            if(apple.getColor().equals(Color.RED)){
                result.add(apple);
            }
        }
        return result;
    }

    public static List<Apple> filterApplesByColor(List<Apple> apples, Color color){
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
            if(apple.getColor().equals(color)){
                result.add(apple);
            }
        }
        return result;
    }

    public static List<Apple> filterApplesByWeight(List<Apple> apples, int weight){
        List<Apple> result = new ArrayList<>();
        for(Apple apple : apples){
            if(apple.getWeight() > weight){
                result.add(apple);
            }
        }
        return result;
    }

    // public static List<Apple> filterApples(List<Apple> apples, ApplePredicateInterface predicate){
    //     List<Apple> result = new ArrayList<>();
    //     for(Apple apple : apples){
    //         if(predicate.test(apple)){
    //             result.add(apple);
    //         }
    //     }
    //     return result;
    // }

    public static List<Apple> filterApples(List<Apple> apples, Predicate<Apple> predicate){
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
          if(predicate.test(apple)){
            result.add(apple);
          }  
        }
        return result;
    }
}

