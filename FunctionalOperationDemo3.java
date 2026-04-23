package Optional;


import java.util.Optional;

public class FunctionalOperationDemo3 {
    public static void main(String[] args) {
        Optional<String> name = Optional.of("Java");
        Optional<String> nullOptional = Optional.ofNullable(null);

        // A. ifPresent()
        // B. map()
        // C. filter()

        // A. ifPresent() : is used to check that values is present or not in optional.If present then do something means define function or write code. It takes Consumer means Consumer take one input and give no output. If value not present then it print nothing
        name.ifPresent(value -> {
            System.out.println(value);
            System.out.println("Hey");
        });

        // concise way -> Method references
//        name.ifPresent(System.out::println);

        nullOptional.ifPresent(value -> {
            System.out.println(value);
            System.out.println("Hey");
        });

        // B. map() : Used in transforming. It returns optional. Here String but wrapped in optional. So optional mei store krna hoga
        Optional<String> capital = name.map(value -> value.toUpperCase());
        System.out.println(capital.orElse("default"));

        // Method reference
//        Optional<String> capital = name.map(String::toUpperCase);
//        System.out.println(capital.orElse("default"));

        Optional<String> capital1 = nullOptional.map(value -> value.toUpperCase());
        System.out.println(capital1.orElse("default"));

        // C. filter()
        System.out.println("============ FILTER 1 ==============");
        Optional<String> temp = name.filter(n -> n.startsWith("A"));
        temp.ifPresent( value -> System.out.println(value));
        // If "A" se start ho rha then value print hoga otherwise kuch bhi print nhi
        System.out.println("============ Filter 1 END ==============");

        System.out.println("============ FILTER 2 ==============");
        Optional<String> temp1 = name.filter(n -> n.startsWith("J"));
        temp1.ifPresent( value -> System.out.println(value));
        System.out.println("============ FILTER 2 END ==============");

        // concise
        name.filter(n -> n.startsWith("J"))
                .ifPresent( value -> System.out.println(value));

        System.out.println("== Value not present + FILTER 3 ==");
        nullOptional.filter(n -> n.startsWith("J"))
                .ifPresent( value -> System.out.println(value));
        System.out.println("== Value not present + FILTER 3 END ==");

        // Combined all operation
        name.filter(n -> n.startsWith("J"))
                .map(value -> value.toUpperCase())
                .ifPresent(value -> System.out.println("Combined: " + value));

        // concise : Method Reference
        System.out.println("============ FILTER 4 ==============");
        name.filter(n -> n.startsWith("F"))
                .map(String::toUpperCase)
                .ifPresent(value -> System.out.println("Combined concise: " + value));
        System.out.println("============ FILTER 4 END ==============");

        Optional<Integer> num = Optional.of(10);
        Optional<Integer> r = num.filter(n -> n > 5);
        System.out.println(r);

// Note :: Method return mei optional return kar skte hai. But see pics in this folder.





    }
}
