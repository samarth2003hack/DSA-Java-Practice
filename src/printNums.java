public class printNums {
    public static void revNums (int b) {
        if (b == 0) {
            return;
        }
        System.out.println(b + " " );
        revNums(b-1);

        }

    public static void main(String [] args){
        revNums(10);
    }
}
