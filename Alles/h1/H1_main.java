package h1;

public class H1_main {
    public static void main(String [] args){
        int [] a = {2, 0, 2, 5};
        int [] b = {5, 2, 0, 2};
        System.out.println(isMirrorArray(a,b));
    }
    public static boolean isMirrorArray(int [] a, int [] b){
        boolean tracker = true;

        if(a.length == b.length){
            for (int i = 0; i < a.length; i++){
                if(a[i] != b[b.length - 1 - i]){
                    tracker = false;
                }
            }
        }else {
            tracker = false;
        }
        return tracker;
    }
}
