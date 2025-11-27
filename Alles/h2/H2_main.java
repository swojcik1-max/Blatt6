package h2;

public class H2_main {
    public static void main(String[] arg) {
        int a[] = {0, 0, 0, 0};
        int b[] = new int[4];
        System.out.println(compareArray(a,b));
    }
    public static boolean compareArray(int [] a, int [] b) {
        boolean tracker = true;
        boolean temp = true;
        int i = 0;
        if (a.length == b.length) {
            while (i < a.length) {
                if (a[i] == b[i]) {
                    tracker = true;
                } else if (a[i] != b[i]) {
                    temp = false;
                }

                i += 1;
            }
            tracker = temp;
        } else {
            tracker = false;
        }
        return tracker;

    }
}
