class Solution {
    public int solution(String binomial) {
        String[] bits = binomial.split(" ");
        int a = Integer.parseInt(bits[0]);
        int b = Integer.parseInt(bits[2]);
        switch(bits[1]) {
            case "+":
                return a+b;
            case "-":
                return a-b;
            case "*":
                return a*b;
        }
        return 0;
    }
}