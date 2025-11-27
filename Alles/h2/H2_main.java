package h2;

public class H2_main {
    public static void main(String[] arg) {
        int a[] = {0, 0, 0, 0};
        int b[] = new int[4];
        System.out.println(compareArray(a,b));
    }
    public static boolean compareArray(int [] a, int [] b) {
        boolean tracker = true;
        int i = 0;
        if (a.length == b.length) {
            while (i < a.length) {
                if (a[i] != b[i]) {
                    tracker = false;
                }

                i += 1;
            }
        } else {
            tracker = false;
        }
        return tracker;

    }
}
