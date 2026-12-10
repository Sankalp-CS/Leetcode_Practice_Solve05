
class Solution {
    public double myPow(double x, int n) {

        if (n == 0) {
            return 1.0;
        }

        if (x == 0) {
            return n < 0 ? Double.POSITIVE_INFINITY : 0.0;
        }

        double result = Math.exp(n * Math.log(Math.abs(x)));

        if (x < 0 && n % 2 != 0) {
            result = -result;
        }

        return result;
    }
}
