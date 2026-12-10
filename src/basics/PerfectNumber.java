package basics;

public class PerfectNumber {
        public boolean checkPerfectNumber(int num) {
            int number = num;
            int x = 1;
            int sum = 0;
            if(num <= 0) return false;
            if(num == 1) return false;
            while(x * x <= num){
                if(num % x == 0){
                    sum += x;
                    if(num / x != x) sum += num / x;
                }
                x++;
            }
            return num == sum - num;
        }
    }
// failed to mark the divisors of perfect square , where same number is counted twice at first approach
//Mistake: perfect squares double-counted, fixed with num / x != x
