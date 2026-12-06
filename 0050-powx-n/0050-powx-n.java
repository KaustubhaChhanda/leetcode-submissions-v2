class Solution {
    public double myPow(double x, int n) {
        if (x == 1) return 1;
        if (x == -1) return (n % 2 == 0) ? 1 : -1;

        boolean isNeg = false;

        long nL = n;

        if (n < 0) {
            nL = -n;
            isNeg = true;
        }

        return isNeg ? 1 / pow(x, nL) : pow(x, nL);
    }

    private double pow(double x, long n) {
        if (n == 0) {
            return 1;
        }

        if (n == 1) {
            return x;
        }

        double val = pow(x, n / 2);

        if (n % 2 == 0) {
            return val * val;
        } else {
            return x * val * val;
        }
    }
}