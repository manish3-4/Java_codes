public class AssertionExample {
    public static void main(String[] args) {
        int x = 10;
        
        // Assertion: x must be positive
        assert x > 0 : "x should be positive";
        
        System.out.println("x is positive");
    }
}
