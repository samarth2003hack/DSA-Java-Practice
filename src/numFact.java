public class numFact {
    public static int fact(int num){
        if(num==0){
            return 1;
        }
        int fact = num*fact(num-1);
        return fact;
    }

    public static void main(String[] args) {
        System.out.println(fact(5));
    }
}
