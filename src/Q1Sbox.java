import java.util.function.IntUnaryOperator;

/**
 * Q1SBox.java -- Q-1: AES S-Box and Inverse S-Box (Stallings sec 6.3, Fig 6.6).
 *
 * Three 16x16 tables, built in this order:
 *   1) table of multiplicative inverses (via xGCD)
 *   2) S-Box         = affine transform of every inverse
 *   3) Inverse S-Box = inverse affine transform, then inverse again
 */
public class Q1SBox {

    private static int bit(int x, int i) { return (x >> i) & 1; }

    // Forward affine transform (the matrix of Fig 6.6):
    //   b'_i = b_i ^ b_(i+4) ^ b_(i+5) ^ b_(i+6) ^ b_(i+7) ^ c_i,  c = {63}
    public static int affine(int b) {
        int out = 0;
        for (int i = 0; i < 8; i++) {
            int v = bit(b, i) ^ bit(b, (i + 4) % 8) ^ bit(b, (i + 5) % 8)
                    ^ bit(b, (i + 6) % 8) ^ bit(b, (i + 7) % 8) ^ bit(0x63, i);
            out |= v << i;
        }
        return out;
    }

    // Inverse affine transform:
    //   b'_i = b_(i+2) ^ b_(i+5) ^ b_(i+7) ^ d_i,  d = {05}
    public static int invAffine(int b) {
        int out = 0;
        for (int i = 0; i < 8; i++) {
            int v = bit(b, (i + 2) % 8) ^ bit(b, (i + 5) % 8)
                    ^ bit(b, (i + 7) % 8) ^ bit(0x05, i);
            out |= v << i;
        }
        return out;
    }

    // Build a 16x16 array: row = high nibble, column = low nibble.
    private static int[][] table(IntUnaryOperator f) {
        int[][] t = new int[16][16];
        for (int r = 0; r < 16; r++)
            for (int c = 0; c < 16; c++)
                t[r][c] = f.applyAsInt(r * 16 + c);
        return t;
    }

    public static int[][] generateInverseTable() {                     // step 1
        return table(Aes::polyInverse);
    }

    public static int[][] generateSBox() {                             // step 2
        int[][] inv = generateInverseTable();
        return table(x -> affine(inv[x >> 4][x & 15]));
    }

    public static int[][] generateInvSBox() {                          // step 3
        int[][] inv = generateInverseTable();
        return table(y -> {
            int z = invAffine(y);                  // undo the affine step first
            return inv[z >> 4][z & 15];            // then take the inverse
        });
    }

    public static final int[][] SBOX = generateSBox();
    public static final int[][] INV_SBOX = generateInvSBox();

    // Look up one byte (used later by Q5).
    public static int subByte(int b, boolean inverse) {
        int[][] t = inverse ? INV_SBOX : SBOX;
        return t[(b >> 4) & 15][b & 15];
    }

    public static void main(String[] args) {
        Aes.printTable(generateInverseTable(), "Table of modular inverses over m(x)");
        Aes.printTable(SBOX, "AES S-Box (encryption)");
        Aes.printTable(INV_SBOX, "AES Inverse S-Box (decryption)");
    }
}