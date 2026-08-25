package Abstract_Anonymous_Lambda_FI_Explanation;

public class Main {

    // A functional interface is an interface that contains only one method.

    interface Example {
        double onlyMethod();
    }

    // We may want fast, easy overriding of this method. Sometimes we don't want to make classes, then have them implement this FI - we want it done easier.
    // So we use Anonymous classes. These are classes that we define instantly as instances of the interface, and we override the method in the moment of instantiation.

    Example anonymousExample = new Example() {
        @Override
        public double onlyMethod() {
            return 100;
        }
    };

    // This works, especially for interfaces with few methods. However, with FI where there is only one method, there's an even easier way: lambda expressions.

    Example lambdaExample = () -> 200;

    // This is equivalent to: "for the overridden method, take in nothing () and output -> 200".
    // Or, for more complex logic:

    Example lambdaComplexExample = () -> {
        System.out.println("This is more complex logic");
        return 201;
    };

    // Abstract classes are ones that exist only to be inherited from. These classes may declare abstract methods, which are contractual obligations to children, that is, they must be overridden by children. For both, the "abstract" keyword is used.


}
