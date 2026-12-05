class Solution {
    public int solution(int order) {
        int ans = 0;
        while(order!=0) {
            
            int chk = order%10;
            order /= 10;
            if(chk==0) continue;
            if(chk%3 == 0) ans++;
            
        }
        return ans;
    }
}