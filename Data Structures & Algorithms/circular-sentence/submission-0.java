class Solution {
    public boolean isCircularSentence(String sentence) {
        String[] arr = sentence.split(" ");
        int len = arr.length;
        if(len == 1 && sentence.charAt(0) == sentence.charAt(sentence.length() - 1)){
            return true;
        }

        if(arr[len - 1].charAt(arr[len - 1].length() - 1) != arr[0].charAt(0)){
            return false;
        }

        Map<Character, Character> m = new HashMap<>();
        boolean flag = false;
        for(int i = 1; i < len; i++){
            if(arr[i].charAt(0) == arr[i - 1].charAt(arr[i - 1].length() - 1)){
                flag = true;
            } else{
                flag = false;
                break;
            }
        }

        return flag;
    }
}
