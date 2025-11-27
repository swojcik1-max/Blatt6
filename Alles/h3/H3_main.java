package h3;

public class H3_main {
    public static void main(String [] args){
        int [] a = {1 ,1 , 1, 4};
        int [] b = {1 ,1 , 1, 4};
        System.out.println(compareArrayVal(a, b));
    }
    public static int [] numberOfNumbers(int[] a){
        int [] counter = new int[10];
        for(int i = 0; i < a.length; i++){
            for(int x = 0; x < 10; x++) {
                if (a[i] == x) {
                    counter[x] += 1;
                }
            }
        }
        return counter;
    }
    public static boolean compareArrayVal(int [] a, int [] b) {
        boolean sameNum = true;
        if(a.length == b.length) {
            for (int i = 0; i < numberOfNumbers(a).length; i++) {
                if((numberOfNumbers(a)[i]) != numberOfNumbers(b)[i] ){
                    sameNum = false;
                }
            }
        }else {
            sameNum = false;
        }
        return sameNum;

    }

}
