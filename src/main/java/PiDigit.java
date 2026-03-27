public final class PiDigit {
    private PiDigit() {}

    // n is 1-based: n=1 => 141592653
    public static int get9Digits(long n) {
        final long B = 10;
        final long eps = 20;

        long N = (long) ((n + eps) * Math.log(B) / Math.log(2));
        double sum = 0.0;

        for (long a = 3; a <= 2 * N; a = nextPrime(a)) {

            long vmax = (long) (Math.log(2 * N) / Math.log(a));

            long m = 1;
            for (long i = 0; i < vmax; i++) m *= a;

            long v = 0;
            long s = 0;

            long A = 1;
            long b = 1;

            long kq = 1;
            long kq2 = 1;

            for (long k = 1; k <= N; k++) {

                long t = k;

                if (kq >= a) {
                    do { t /= a; v--; } while ((t % a) == 0);
                    kq = 0;
                }
                kq++;
                b = mulMod(b, t, m);

                t = (2 * k - 1);

                if (kq2 >= a) {
                    if (kq2 == a) {
                        do { t /= a; v++; } while ((t % a) == 0);
                    }
                    kq2 -= a;
                }
                A = mulMod(A, t, m);
                kq2 += 2;

                if (v > 0) {
                    long Ainv = modInverse(A, m);

                    long term = mulMod(Ainv, b, m);
                    term = mulMod(term, k, m);

                    for (long i = v; i < vmax; i++)
                        term = mulMod(term, a, m);

                    s += term;
                    if (s >= m) s -= m;
                }
            }

            long Bpow = powMod(B, n - 1, m);
            s = mulMod(s, Bpow, m);

            sum = (sum + (double) s / (double) m) % 1.0;
        }

        return (int) (sum * 1e9);
    }

    public static int get1Digit(long position) {
        int block = get9Digits(position);
        String s = String.format("%09d", block);
        return s.charAt(0) - '0';
    }

    private static long mulMod(long a, long b, long m) {
        return (a * b) % m;
    }

    private static long modInverse(long a, long n) {
        long i = n, v = 0, d = 1;
        while (a > 0) {
            long t = i / a, x = a;
            a = i % x;
            i = x;
            x = d;
            d = v - t * x;
            v = x;
        }
        v %= n;
        if (v < 0) v = (v + n) % n;
        return v;
    }

    private static long powMod(long a, long b, long m) {
        if (b == 0) return 1;
        if (b == 1) return a % m;
        long p = powMod(a, b / 2, m);
        long res = (p * p) % m;
        if ((b & 1) == 1) res = (res * (a % m)) % m;
        return res;
    }

    private static boolean isPrime(long n) {
        if (n == 2 || n == 3) return true;
        if (n < 2 || n % 2 == 0 || n % 3 == 0) return false;
        long sqrt = (long) Math.sqrt(n) + 1;
        for (long i = 6; i <= sqrt; i += 6) {
            if (n % (i - 1) == 0) return false;
            if (n % (i + 1) == 0) return false;
        }
        return true;
    }

    private static long nextPrime(long n) {
        for (long i = n + 1;; i++)
            if (isPrime(i)) return i;
    }
}