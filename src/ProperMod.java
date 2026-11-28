/*
 * CS3626 HW01

 */
public class ProperMod {

    // Holds  two results
    static String[] properMod(long a, long b) {
        if (b == 0) {

            //divide by zero check
            return new String[] {"Invalid", "Invalid"};
        }

        long q = Math.floorDiv(a, b);
        //rounding DOWN
        long r = a - b * q;
        //  remainder from a = bq + r

        if (r < 0) {
            r = r - b;
            q = q + 1;
        }
        return new String[] {String.valueOf(q), String.valueOf(r)};
    }

    public static void main(String[] args) {
        long[][] tests = {
                {-8, -8}, {-8, -7}, {-8, -1}, {-8, -0}, {-8, 0},
                {-8, 1}, {-8, 7}, {-8, 8},
                {1101574313L, 3373}, {1101574313L, -3373}
        };
        for (long[] t : tests) {
            String[] res = properMod(t[0], t[1]);
            System.out.println(t[0] + " mod " + t[1]
                    + ":  q = " + res[0] + ", r = " + res[1]);
        }
    }
}
