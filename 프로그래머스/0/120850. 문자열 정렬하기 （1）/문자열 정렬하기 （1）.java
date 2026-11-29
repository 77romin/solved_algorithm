import java.util.PriorityQueue;

class Solution {
    public int[] solution(String my_string) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        String[] strBits = my_string.split("");
        for(String strBit : strBits) {
            if(!strBit.equals("0") &&
               !strBit.equals("1") && 
               !strBit.equals("2") && 
               !strBit.equals("3") && 
               !strBit.equals("4") && 
               !strBit.equals("5") && 
               !strBit.equals("6") && 
               !strBit.equals("7") && 
               !strBit.equals("8") && 
               !strBit.equals("9") ) 
                continue;
            
            int num = Integer.parseInt(strBit);
            pq.add(num);
        }
        int[] ans = new int[pq.size()];
        int cnt = 0;
        while(!pq.isEmpty()) {
            ans[cnt++] = pq.remove();
        }
        return ans;
    }
}