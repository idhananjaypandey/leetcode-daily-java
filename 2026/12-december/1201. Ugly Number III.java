class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = lcm(la, lb);
        long ac = lcm(la, lc);
        long bc = lcm(lb, lc);
        long abc = lcm(la, bc);

        long l = 1;
        long r = 2_000_000_000L;

        while (l < r) {
            long m = l + (r - l) / 2;
            long count = m / la + m / lb + m / lc - m / ab - m / ac - m / bc + m / abc;
            if (count >= n) {
                r = m;
            } else {
                l = m + 1;
            }
        }

        return (int) l;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}