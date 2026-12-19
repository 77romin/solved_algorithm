class Solution {
    public String solution(String n_str) {
        String answer = "";
        boolean isZero = true;
        String[] n_strBits = n_str.split("");
        for(String n_strBit : n_strBits) {
            if(n_strBit.equals("0")) {
                if(isZero) continue;
                else answer += n_strBit;
            } else {
                isZero = false;
                answer += n_strBit;
            }
        }
        return answer;
    }
}