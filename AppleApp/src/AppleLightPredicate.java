public class AppleLightPredicate implements ApplePredicateInterface{

    @Override
    public boolean test(Apple apple) {
        return apple.getWeight() <= 150;
    }

}
