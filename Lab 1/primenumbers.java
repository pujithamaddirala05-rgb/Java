public class primenumbers {
    public static void main(String[] args) {

        int[] arr = {2, 5, 8, 11, 15, 17};

        System.out.println("Prime Numbers:");

        for (int num : arr) {

            boolean prime = true;

            if (num < 2)
                prime = false;

            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime)
                System.out.println(num);
        }
    }
}