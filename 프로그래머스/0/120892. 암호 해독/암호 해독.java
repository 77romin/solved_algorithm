class Solution {
    public String solution(String cipher, int code) {
        String answer = "";
        int cnt = 1;
        String[] strBits = cipher.split("");
        for(String strBit : strBits) {
            if(cnt%code==0)
                answer += strBit;
            cnt++;
        }
        return answer;
    }
}