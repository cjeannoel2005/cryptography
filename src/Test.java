import java.util.Arrays;


public class TestQ1Q3 {
    static int passed = 0, failed = 0;   // counts of passed, failed checks

    // Prints PASS or FAIL for one check
    static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("PASS  " + name); }
        else    { failed++; System.out.println("FAIL  " + name); }
    }

    // Makes a 4x4 grid whose first column is c and the rest are 0
    static int[][] col(int... c) {
        int[][] s = new int[4][4];
        for (int r = 0; r < 4; r++) s[r][0] = c[r];
        return s;
    }


    static final String[] DOC_INVERSES = {
            "00 01 8D F6 CB 52 7B D1 E8 4F 29 C0 B0 E1 E5 C7",
            "74 B4 AA 4B 99 2B 60 5F 58 3F FD CC FF 40 EE B2",
            "3A 6E 5A F1 55 4D A8 C9 C1 0A 98 15 30 44 A2 C2",
            "2C 45 92 6C F3 39 66 42 F2 35 20 6F 77 BB 59 19",
            "1D FE 37 67 2D 31 F5 69 A7 64 AB 13 54 25 E9 09",
            "ED 5C 05 CA 4C 24 87 BF 18 3E 22 F0 51 EC 61 17",
            "16 5E AF D3 49 A6 36 43 F4 47 91 DF 33 93 21 3B",
            "79 B7 97 85 10 B5 BA 3C B6 70 D0 06 A1 FA 81 82",
            "83 7E 7F 80 96 73 BE 56 9B 9E 95 D9 F7 02 B9 A4",
            "DE 6A 32 6D D8 8A 84 72 2A 14 9F 88 F9 DC 89 9A",
            "FB 7C 2E C3 8F B8 65 48 26 C8 12 4A CE E7 D2 62",
            "0C E0 1F EF 11 75 78 71 A5 8E 76 3D BD BC 86 57",
            "0B 28 2F A3 DA D4 E4 0F A9 27 53 04 1B FC AC E6",
            "7A 07 AE 63 C5 DB E2 EA 94 8B C4 D5 9D F8 90 6B",
            "B1 0D D6 EB C6 0E CF AD 08 4E D7 E3 5D 50 1E B3",
            "5B 23 38 34 68 46 03 8C DD 9C 7D A0 CD 1A 41 1C" };

    static final String[] DOC_SBOX = {
            "63 7C 77 7B F2 6B 6F C5 30 01 67 2B FE D7 AB 76",
            "CA 82 C9 7D FA 59 47 F0 AD D4 A2 AF 9C A4 72 C0",
            "B7 FD 93 26 36 3F F7 CC 34 A5 E5 F1 71 D8 31 15",
            "04 C7 23 C3 18 96 05 9A 07 12 80 E2 EB 27 B2 75",
            "09 83 2C 1A 1B 6E 5A A0 52 3B D6 B3 29 E3 2F 84",
            "53 D1 00 ED 20 FC B1 5B 6A CB BE 39 4A 4C 58 CF",
            "D0 EF AA FB 43 4D 33 85 45 F9 02 7F 50 3C 9F A8",
            "51 A3 40 8F 92 9D 38 F5 BC B6 DA 21 10 FF F3 D2",
            "CD 0C 13 EC 5F 97 44 17 C4 A7 7E 3D 64 5D 19 73",
            "60 81 4F DC 22 2A 90 88 46 EE B8 14 DE 5E 0B DB",
            "E0 32 3A 0A 49 06 24 5C C2 D3 AC 62 91 95 E4 79",
            "E7 C8 37 6D 8D D5 4E A9 6C 56 F4 EA 65 7A AE 08",
            "BA 78 25 2E 1C A6 B4 C6 E8 DD 74 1F 4B BD 8B 8A",
            "70 3E B5 66 48 03 F6 0E 61 35 57 B9 86 C1 1D 9E",
            "E1 F8 98 11 69 D9 8E 94 9B 1E 87 E9 CE 55 28 DF",
            "8C A1 89 0D BF E6 42 68 41 99 2D 0F B0 54 BB 16" };

    static final String[] DOC_INV_SBOX = {
            "52 09 6A D5 30 36 A5 38 BF 40 A3 9E 81 F3 D7 FB",
            "7C E3 39 82 9B 2F FF 87 34 8E 43 44 C4 DE E9 CB",
            "54 7B 94 32 A6 C2 23 3D EE 4C 95 0B 42 FA C3 4E",
            "08 2E A1 66 28 D9 24 B2 76 5B A2 49 6D 8B D1 25",
            "72 F8 F6 64 86 68 98 16 D4 A4 5C CC 5D 65 B6 92",
            "6C 70 48 50 FD ED B9 DA 5E 15 46 57 A7 8D 9D 84",
            "90 D8 AB 00 8C BC D3 0A F7 E4 58 05 B8 B3 45 06",
            "D0 2C 1E 8F CA 3F 0F 02 C1 AF BD 03 01 13 8A 6B",
            "3A 91 11 41 4F 67 DC EA 97 F2 CF CE F0 B4 E6 73",
            "96 AC 74 22 E7 AD 35 85 E2 F9 37 E8 1C 75 DF 6E",
            "47 F1 1A 71 1D 29 C5 89 6F B7 62 0E AA 18 BE 1B",
            "FC 56 3E 4B C6 D2 79 20 9A DB C0 FE 78 CD 5A F4",
            "1F DD A8 33 88 07 C7 31 B1 12 10 59 27 80 EC 5F",
            "60 51 7F A9 19 B5 4A 0D 2D E5 7A 9F 93 C9 9C EF",
            "A0 E0 3B 4D AE 2A F5 B0 C8 EB BB 3C 83 53 99 61",
            "17 2B 04 7E BA 77 D6 26 E1 69 14 63 55 21 0C 7D" };

    // True if every cell of our table equals the table
    static boolean sameAsDocument(int[][] ours, String[] doc) {
        for (int r = 0; r < 16; r++) {
            String[] cells = doc[r].split(" ");
            for (int c = 0; c < 16; c++)
                if (ours[r][c] != Integer.parseInt(cells[c], 16)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        // Helper function checks
        check("degree(0x15)=4", Aes.degree(0x15) == 4);
        check("degree(1)=0",    Aes.degree(1) == 0);
        check("degree(0)=-1",   Aes.degree(0) == -1);
        check("57*83=C1 (FIPS-197)", Aes.polyMul(0x57, 0x83) == 0xC1);
        check("57*13=FE (FIPS-197)", Aes.polyMul(0x57, 0x13) == 0xFE);
        check("inverse(95)=8A (document table)", Aes.polyInverse(0x95) == 0x8A);
        check("inverse(53)=CA", Aes.polyInverse(0x53) == 0xCA);
        boolean allInv = true;
        for (int a = 1; a < 256; a++)
            if (Aes.polyMul(a, Aes.polyInverse(a)) != 1) allInv = false;
        check("a * inverse(a) = 1 for all a=1..255", allInv);

        // Q1 checks
        int[][] S = Q1SBox.SBOX, I = Q1SBox.INV_SBOX;
        check("S[0][0]=63", S[0][0] == 0x63);
        check("S[5][3]=ED", S[5][3] == 0xED);
        check("S[9][5]=2A (document table)", S[9][5] == 0x2A);
        check("S[F][F]=16", S[15][15] == 0x16);
        check("InvS[0][0]=52", I[0][0] == 0x52);
        check("InvS[2][A]=95", I[2][10] == 0x95);
        check("S-Box row 0 = document table", Arrays.equals(S[0], new int[]
                {0x63,0x7C,0x77,0x7B,0xF2,0x6B,0x6F,0xC5,0x30,0x01,0x67,0x2B,0xFE,0xD7,0xAB,0x76}));
        check("S-Box row F = document table", Arrays.equals(S[15], new int[]
                {0x8C,0xA1,0x89,0x0D,0xBF,0xE6,0x42,0x68,0x41,0x99,0x2D,0x0F,0xB0,0x54,0xBB,0x16}));
        check("Table of inverses = document table (all 256 cells)", sameAsDocument(Q1SBox.generateInverseTable(), DOC_INVERSES));
        check("S-Box = document table (all 256 cells)", sameAsDocument(S, DOC_SBOX));
        check("Inverse S-Box = document table (all 256 cells)", sameAsDocument(I, DOC_INV_SBOX));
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

        // Q2 checks
        int[][] before = { {0xd4,0xe0,0xb8,0x1e}, {0x27,0xbf,0xb4,0x41},
                {0x11,0x98,0x5d,0x52}, {0xae,0xf1,0xe5,0x30} };
        int[][] after  = { {0xd4,0xe0,0xb8,0x1e}, {0xbf,0xb4,0x41,0x27},
                {0x5d,0x52,0x11,0x98}, {0x30,0xae,0xf1,0xe5} };
        check("ShiftRows FIPS-197 round 1", Arrays.deepEquals(Q2Shift.shiftRows(before, false), after));
        check("Inverse ShiftRows recovers input", Arrays.deepEquals(Q2Shift.shiftRows(after, true), before));

        // Q3 checks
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
}}