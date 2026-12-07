import java.util.HashSet;

class Solution {
    public int solution(int[] num_list, int n) {
        int answer = 0;
        HashSet<Integer> hashSet = new HashSet<>();
        for(int num : num_list)
            hashSet.add(num);
        
        return hashSet.contains(n) ? 1 : 0;
    }
}