public class TwinPrimes {
    public static boolean isPrime(int num) {
        if (num % 2 == 0) return num == 2;  // Only 2 is an even prime
        if (num % 3 == 0) return num == 3;  // Handle 3
        
        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) return false;
        }
        return true;
    }
    
    public static void findTwinPrimes(int limit) {
        for (int i = 2; i < limit - 1; i++) {
            if (isPrime(i) && isPrime(i + 2)) {
                System.out.printf("(%d, %d) ", i, i + 2);
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("Twin primes less than 100:");
        findTwinPrimes(100);
    }
}