import java.util.Arrays;

/** Simple self-contained tests (no JUnit needed). Run: java TestQ1Q3 */
public class TestQ1Q3 {
    static int passed = 0, failed = 0;

    static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("PASS  " + name); }
        else    { failed++; System.out.println("FAIL  " + name); }
    }

    static int[][] col(int... c) {            // state whose column 0 is c, others 0
        int[][] s = new int[4][4];
        for (int r = 0; r < 4; r++) s[r][0] = c[r];
        return s;
    }

    public static void main(String[] args) {
        // ---- support functions
        check("degree(0x15)=4", Aes.degree(0x15) == 4);
        check("degree(1)=0",    Aes.degree(1) == 0);
        check("degree(0)=-1",   Aes.degree(0) == -1);
        check("57*83=C1 (FIPS-197)", Aes.polyMul(0x57, 0x83) == 0xC1);
        check("57*13=FE (FIPS-197)", Aes.polyMul(0x57, 0x13) == 0xFE);
        check("inverse(95)=8A (slide 16)", Aes.polyInverse(0x95) == 0x8A);
        check("inverse(53)=CA", Aes.polyInverse(0x53) == 0xCA);
        boolean allInv = true;
        for (int a = 1; a < 256; a++)
            if (Aes.polyMul(a, Aes.polyInverse(a)) != 1) allInv = false;
        check("a * inverse(a) = 1 for all a=1..255", allInv);

        // ---- Q1
        int[][] S = Q1SBox.SBOX, I = Q1SBox.INV_SBOX;
        check("S[0][0]=63", S[0][0] == 0x63);
        check("S[5][3]=ED", S[5][3] == 0xED);
        check("S[9][5]=2A (slide example)", S[9][5] == 0x2A);
        check("S[F][F]=16", S[15][15] == 0x16);
        check("InvS[0][0]=52", I[0][0] == 0x52);
        check("InvS[2][A]=95", I[2][10] == 0x95);
        check("S row 0 matches published table", Arrays.equals(S[0], new int[]
                {0x63,0x7C,0x77,0x7B,0xF2,0x6B,0x6F,0xC5,0x30,0x01,0x67,0x2B,0xFE,0xD7,0xAB,0x76}));
        check("S row F matches published table", Arrays.equals(S[15], new int[]
                {0x8C,0xA1,0x89,0x0D,0xBF,0xE6,0x42,0x68,0x41,0x99,0x2D,0x0F,0xB0,0x54,0xBB,0x16}));
        boolean round = true; boolean[] seen = new boolean[256];
        for (int x = 0; x < 256; x++) {
            if (Q1SBox.subByte(Q1SBox.subByte(x, false), true) != x) round = false;
            if (Q1SBox.subByte(Q1SBox.subByte(x, true), false) != x) round = false;
            seen[S[x >> 4][x & 15]] = true;
        }
        boolean perm = true;
        for (boolean b : seen) if (!b) perm = false;
        check("InvS(S(x)) = x and S(InvS(x)) = x for all x", round);
        check("S-Box is a permutation of 0..255", perm);

        // ---- Q2 (FIPS-197 Appendix B, round 1)
        int[][] before = { {0xd4,0xe0,0xb8,0x1e}, {0x27,0xbf,0xb4,0x41},
                {0x11,0x98,0x5d,0x52}, {0xae,0xf1,0xe5,0x30} };
        int[][] after  = { {0xd4,0xe0,0xb8,0x1e}, {0xbf,0xb4,0x41,0x27},
                {0x5d,0x52,0x11,0x98}, {0x30,0xae,0xf1,0xe5} };
        check("ShiftRows FIPS-197 round 1", Arrays.deepEquals(Q2Shift.shiftRows(before, false), after));
        check("Inverse ShiftRows recovers input", Arrays.deepEquals(Q2Shift.shiftRows(after, true), before));

        // ---- Q3
        int[][][] vec = {
                {{0xdb,0x13,0x53,0x45},{0x8e,0x4d,0xa1,0xbc}},
                {{0xf2,0x0a,0x22,0x5c},{0x9f,0xdc,0x58,0x9d}},
                {{0x01,0x01,0x01,0x01},{0x01,0x01,0x01,0x01}},
                {{0xc6,0xc6,0xc6,0xc6},{0xc6,0xc6,0xc6,0xc6}},
                {{0xd4,0xd4,0xd4,0xd5},{0xd5,0xd5,0xd7,0xd6}},
                {{0x2d,0x26,0x31,0x4c},{0x4d,0x7e,0xbd,0xf8}} };
        boolean mcOk = true;
        for (int[][] v : vec) {
            if (!Arrays.deepEquals(Q3Mix.mixColumns(col(v[0]), false), col(v[1]))) mcOk = false;
            if (!Arrays.deepEquals(Q3Mix.mixColumns(col(v[1]), true),  col(v[0]))) mcOk = false;
        }
        check("MixColumns 6 known column vectors (both directions)", mcOk);
        int[][] mcAfter = { {0x04,0xe0,0x48,0x28}, {0x66,0xcb,0xf8,0x06},
                {0x81,0x19,0xd3,0x26}, {0xe5,0x9a,0x7a,0x4c} };
        check("MixColumns FIPS-197 round 1", Arrays.deepEquals(Q3Mix.mixColumns(after, false), mcAfter));
        check("Inverse MixColumns FIPS-197 round 1", Arrays.deepEquals(Q3Mix.mixColumns(mcAfter, true), after));

        System.out.println("\n" + passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }
}