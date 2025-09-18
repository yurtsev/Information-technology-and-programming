package lr1;

public class Primes {
    public static void main(String[] args) {
        for (int i = 2; i < 100; i++) {
            if (isPrime(i)) {
                System.out.println(i);
            }
        }
    }

    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int d = 2; d <= Math.sqrt(number); d++) {
            if (number % d == 0) {
                return false;
            }
        }
        return true;
    }

}
