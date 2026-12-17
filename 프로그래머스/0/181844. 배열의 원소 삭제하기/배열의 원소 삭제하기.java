import java.util.*;

class Solution {
    public int[] solution(int[] arr, int[] delete_list) {
        List<Integer> resList = new ArrayList<>();

        for (int num : arr) {
            boolean isDeleted = false;
            for (int i = 0; i < delete_list.length; i++) {
                if (num == delete_list[i]) {
                    isDeleted = true;
                    break;
                }
            }
            if (!isDeleted) {
                resList.add(num);
            }
        }

        int[] res = new int[resList.size()];
        for (int i = 0; i < resList.size(); i++) {
            res[i] = resList.get(i);
        }
        return res;
    }
}