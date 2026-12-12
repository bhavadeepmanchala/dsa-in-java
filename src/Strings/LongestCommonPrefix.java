package Strings;
// 14 .Longest Common Prefix
// Mistake (1st submission): compared c with strs[j].charAt(i) without checking i < strs[j].length() in the contion statement
public class LongestCommonPrefix {
        public String longestCommonPrefix(String[] strs) {
            for( int i = 0; i < strs[0].length() ; i++){
                char c = strs[0].charAt(i);
                for ( int j = 1; j < strs.length; j ++){
                    if(i >= strs[j].length() || c != strs[j].charAt(i)){
                        return strs[0].substring(0,i);
                    }
                }
            }
            return strs[0];
        }
    }

// Check length first: || short-circuits, so charAt(i) never runs on a too-short string.