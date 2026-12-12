package Strings;
// problem no: 125 Valid Palindrome
// 1st approach with time complexity O(n)
// space complexity O(1)
public class ValidPalindrome {
        static boolean isPalindrome(String s) {
            if(s.isEmpty()){
                return true;
            }
            int start = 0;
            int last = s.length() - 1;
            while(start <= last){
                char firstchar = s.charAt(start);
                char tailchar = s.charAt(last);
                if(! Character.isLetterOrDigit(firstchar)){
                    start ++;
                }else if(! Character.isLetterOrDigit(tailchar)){
                    last --;
                }else {
                    if(Character.toLowerCase(firstchar) != Character.toLowerCase(tailchar)){
                        return false;
                    }
                    start ++;
                    last --;
                }
            }
            return true;
        }

    public static void main(String[] args) {
        String ab = "Bhavadeep";
        System.out.println(isPalindrome(ab));

    }
    }

    // Alternate approach where it takes extra [O(n)] space (StringBuilder)
/*StringBuilder sb = new StringBuilder();
  for (int i = 0; i < s.length(); i++){
     char c = s.charAt(i);
     (if Character.isLetterOrDigit(c)){
      sb.append(Character.toLowerCase(c));
      }
      }
      String cleaned = sb.toString();
      String reverse = sb.reverse().toString();
      return cleaned.equals(reverse);
      }
      }
 */
