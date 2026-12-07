package basics;
// second submission with slightly better tc
public class Palindrome {
        public boolean isPalindrome(int x) {
            int rev = 0;
            if((x < 0) ||( x % 10 == 0 && x != 0)){
                return false;
            }
            while(x > rev){
                rev = rev * 10 + x % 10;
                x /= 10;
            }
            return (x == rev || rev / 10 == x);
        }
    }



