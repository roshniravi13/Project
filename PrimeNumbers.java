
public class PrimeNumbers {

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        int limit = (int) Math.sqrt(n);
        for (int divisor = 3; divisor <= limit; divisor += 2) {
            if (n % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int start = 1000;
        int end = 10000;

        // Strictly between start and end: (start + 1) up to (end - 1)
        for (int num = start + 1; num < end; num++) {
            if (isPrime(num)) {
                System.out.println(num);
            }
        }
    }
}
