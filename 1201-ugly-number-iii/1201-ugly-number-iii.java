
class Solution {

   
    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    
    static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    
    static long count(long x, long a, long b, long c) {

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long total = x / a + x / b + x / c;

        total -= x / ab;
        total -= x / bc;
        total -= x / ac;

        total += x / abc;

        return total;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;
        long high = 2000000000L;

        while (low < high) {

            long mid = low + (high - low) / 2;

            if (count(mid, a, b, c) >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }
}
