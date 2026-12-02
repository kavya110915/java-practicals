public class Boxing {
    public static void main(String[] args) {
        // Boxing
        int num = 10;
        Integer boxedNum = Integer.valueOf(num); // Boxing
        System.out.println("Boxed Integer: " + boxedNum);

        // Unboxing
        int unboxedNum = boxedNum.intValue(); // Unboxing
        System.out.println("Unboxed Integer: " + unboxedNum);
    }
}