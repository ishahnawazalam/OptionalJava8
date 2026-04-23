package Optional;

import java.util.Optional;

public class OptionalsDemo2 {
    public static void main(String[] args) {

        // Creating optional
        Optional<String> optionalString = Optional.of("Java");
        System.out.println(optionalString);

        // Empty optional
        Optional<String> empty = Optional.empty();
        System.out.println(empty);

        // Null values optional
        Optional<String> mayBe = Optional.ofNullable(null);
        System.out.println(mayBe);

        // Checking values
        System.out.println(optionalString.isPresent());
        System.out.println(mayBe.isPresent());
        System.out.println(mayBe.isEmpty());

        // Retrieve values : get()
        // get() is not a good way to retrieve values from optionals coz if value not present give exception
        System.out.println(optionalString.get());
//        System.out.println(mayBe.get());

        // Safe way se value retrieve krna from optionals
        // A. orElse()
        // B. orElseGet()
        // C. orElseThrow()

        // A. If optional mei values nhi hai then jo default value pass kiye ho orElse() mei wo return kar dega
        System.out.println(optionalString.orElse("default"));
        System.out.println(mayBe.orElse("Default"));
        System.out.println(mayBe.orElse(null));
        String temp = mayBe.orElse("default");

        // B. orElse ke similar hee hai but ye default ki jagah <supplier> leta hai i.e., orElseGet(<supplier>)
        // Agar default value return krni hai then use orElse() and when aap ko kisi function ke through values return krna ho then use orElseGet()
        // <supplier> ek aisi cheez hai jo bina koi parameter liye value supply krta hai
        String result = mayBe.orElseGet(() -> {
            System.out.println("Generating Default value");
            return "default";
        });
        System.out.println(result);

        String result1 = optionalString.orElseGet(() -> {
            System.out.println("Generating Default value");
            return "default";
        });
        System.out.println(result1);

        // C. If value present then return value, and if not present then it is used to throw an exception. It also takes supplier
        String newResult = mayBe.orElseThrow( () -> new RuntimeException("Not found"));
        System.out.println(newResult);

        String newResult1 = optionalString.orElseThrow( () -> new RuntimeException("Not found"));
        System.out.println(newResult1);

















    }
}
