
public class Q3Mix{

    static final int[][] MIX = {
            {0x02, 0x03, 0x01, 0x01},
            {0x01, 0x02, 0x03, 0x01},
            {0x01, 0x01, 0x02, 0x03},
            {0x03, 0x01, 0x01, 0x02} };

    static final int[][] INV_MIX = {
            {0x0E, 0x0B, 0x0D, 0x09},
            {0x09, 0x0E, 0x0B, 0x0D},
            {0x0D, 0x09, 0x0E, 0x0B},
            {0x0B, 0x0D, 0x09, 0x0E} };

    public static int[][] mixColumns(int[][] s, boolean inverse) {
        int[][] m = inverse ? INV_MIX : MIX;
        int[][] out = new int[4][4];
        for (int c = 0; c < 4; c++) {
            for (int r = 0; r < 4; r++) {
                int v = 0;
                for (int k = 0; k < 4; k++)
                    v ^= Aes.polyMul(m[r][k], s[k][c]);   // GF multiply, XOR = add
                out[r][c] = v;
            }
        }
        return out;
    }

    public static void main(String[] args) {
        int[][] s = { {0xDB,0xF2,0x01,0xC6}, {0x13,0x0A,0x01,0xC6},
                {0x53,0x22,0x01,0xC6}, {0x45,0x5C,0x01,0xC6} };
        Aes.printState(s, "Input state");
        int[][] m = mixColumns(s, false);
        Aes.printState(m, "After MixColumns");
        Aes.printState(mixColumns(m, true), "After inverse MixColumns (back to input)");
    }
}
