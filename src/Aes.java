
public class Aes {

    public static final int M_AES = 0x11B;

    
    public static int degree(int a) {
        return 31 - Integer.numberOfLeadingZeros(a);   // a = 0 gives -1
    }

   
    public static int polyMul(int a, int b, int m) {
        int dm = degree(m);
        int result = 0;
        while (b != 0) {
            if ((b & 1) != 0) result ^= a;
            b >>= 1;
            a <<= 1;                           // a = a * x
            if (degree(a) >= dm) a ^= m;       // reduce modulo m(x)
        }
        return result;
    }

    public static int polyMul(int a, int b) { return polyMul(a, b, M_AES); }

    // Plain polynomial division over GF(2): returns {quotient, remainder}.
    public static int[] polyDivMod(int a, int b) {
        int q = 0;
        while (degree(a) >= degree(b)) {
            int shift = degree(a) - degree(b);
            q ^= 1 << shift;                   // add x^shift to quotient
            a ^= b << shift;                   
        }
        return new int[] { q, a };
    }

    public static int polyMulPlain(int a, int b) {
        int r = 0;
        while (b != 0) {
            if ((b & 1) != 0) r ^= a;
            a <<= 1;
            b >>= 1;
        }
        return r;
    }

    
    public static int[] xgcd(int a, int m) {
        int r0 = m, r1 = a;
        int t0 = 0, t1 = 1;
        while (r1 != 0) {
            int[] qr = polyDivMod(r0, r1);
            int q = qr[0], r = qr[1];
            r0 = r1;  r1 = r;
            int tNew = t0 ^ polyMulPlain(q, t1);
            t0 = t1;  t1 = tNew;
        }
        return new int[] { r0, t0 };
    }

    // Multiplicative inverse mod m(x); {00} maps to {00} (AES rule).
    public static int polyInverse(int a, int m) {
        if (a == 0) return 0;
        int[] g = xgcd(a, m);
        if (g[0] != 1) throw new IllegalStateException("no inverse: gcd != 1");
        return g[1];
    }

    public static int polyInverse(int a) { return polyInverse(a, M_AES); }

    // Support function 4: print a 4x4 state box in hex.
    public static void printState(int[][] s, String title) {
        if (!title.isEmpty()) System.out.println(title);
        for (int[] row : s) {
            StringBuilder sb = new StringBuilder("  ");
            for (int b : row) sb.append(String.format("%02X ", b));
            System.out.println(sb);
        }
        System.out.println();
    }

    // Print a 16x16 table in hex.
    public static void printTable(int[][] t, String title) {
        if (!title.isEmpty()) System.out.println(title);
        StringBuilder h = new StringBuilder("      ");
        for (int c = 0; c < 16; c++) h.append(String.format(" %X ", c));
        System.out.println(h);
        for (int r = 0; r < 16; r++) {
            StringBuilder sb = new StringBuilder(String.format("  %X   ", r));
            for (int c = 0; c < 16; c++) sb.append(String.format("%02X ", t[r][c]));
            System.out.println(sb);
        }
        System.out.println();
    }
}
