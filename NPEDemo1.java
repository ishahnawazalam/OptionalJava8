package Optional;

public class NPEDemo1 {
    public static void main(String[] args) {
        // String mei by default null hee hota hai if not initialized
        String name = null;
//        System.out.println(name.length());
        // will produce nullpointerException

        // How to handle null values in old java ?
        if(name != null)
            System.out.println(name.length());
        else
            System.out.println("No value in name variable");
        // Not a clean code to handle null :
        // So Java 8 introduce a concept called Optional




    }
}
