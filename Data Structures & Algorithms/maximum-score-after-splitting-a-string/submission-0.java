class Solution {
    public int maxScore(String s) {
        int max = Integer.MIN_VALUE;

        for(int i = 1; i < s.length(); i++){
            int left = countFreq(s.substring(0, i), false);
            int right = countFreq(s.substring(i), true);

            max = Math.max(max , (left + right));
        }

        return max;
    }

    private static int countFreq(String str, boolean flag){
        int cnt = 0;
        if(flag){
            for(int i = 0; i < str.length(); i++){
                if(str.charAt(i) == '1'){
                    cnt++;
                }
            }
        } else{
            for(int i = 0; i < str.length(); i++){
                if(str.charAt(i) == '0'){
                    cnt++;
                }
            }
        }

        return cnt;
    }
}