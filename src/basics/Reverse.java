package basics;

public class Reverse {
    public static void main(String[] args) {
        System.out.println("i");
    }
    public static int reverse(int x) {
        int rem = 0;
        int rev = 0;
        while(x != 0){
            rem = x % 10;
            x = x / 10;
            if( rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE / 10 ){
                return 0;
            }
            rev = rev * 10 + rem;
        }
        return rev;
    }
}

// failed to check the overflow at first submission