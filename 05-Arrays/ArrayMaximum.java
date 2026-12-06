public class ArrayMaximum {
    public static void main(String[] args) {
        int[] numbers = {15, 40, 10, 80, 25};
        int maximum = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maximum) {
                maximum = numbers[i];
            }
        }

        System.out.println("Maximum number: " + maximum);
    }
}
