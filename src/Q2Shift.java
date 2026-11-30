
public class Q2Shift {

    public static int[][] shiftRows(int[][] s, boolean inverse) {
        int[][] out = new int[4][4];
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                // new[r][c] takes the byte r places to the right (encrypt)
                // or r places to the left (decrypt)
                int src = inverse ? (c - r + 4) % 4 : (c + r) % 4;
                out[r][c] = s[r][src];
            }
        }
        return out;
    }

    public static void main(String[] args) {
        int[][] s = { {0x00,0x01,0x02,0x03}, {0x10,0x11,0x12,0x13},
                {0x20,0x21,0x22,0x23}, {0x30,0x31,0x32,0x33} };
        Aes.printState(s, "Input state");
        int[][] e = shiftRows(s, false);
        Aes.printState(e, "After ShiftRows (encrypt)");
        Aes.printState(shiftRows(e, true), "After inverse ShiftRows (back to input)");
    }
}
