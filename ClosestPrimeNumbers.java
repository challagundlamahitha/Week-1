
class ClosestPrimeNumbers {

    // Method to check whether a number is prime
    public boolean isPrime(int n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public int[] closestPrimes(int left, int right) {

        int num1 = -1;
        int num2 = -1;

        int prev = -1;
        int minDiff = Integer.MAX_VALUE;

        for (int i = left; i <= right; i++) {

            if (isPrime(i)) {

                if (prev != -1) {

                    int diff = i - prev;

                    if (diff < minDiff) {
                        minDiff = diff;

                        num1 = prev;
                        num2 = i;
                    }
                }

                prev = i;
            }
        }

        return new int[]{num1, num2};
    }

    public static void main(String[] args) {

        Solution obj = new Solution();

        int left = 10;
        int right = 19;

        int[] result = obj.closestPrimes(left, right);

        System.out.println("[" + result[0] + ", " + result[1] + "]");
    }
}
