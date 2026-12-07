import java.util.*;

class Solution {
    public int solution(int num, int k) {
        String str = String.valueOf(num);
        char target = (char) (k+'0');
        int idx = str.indexOf(target);
        
        return idx==-1 ? -1 : idx+1;
    }
}