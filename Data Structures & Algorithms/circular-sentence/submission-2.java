class Solution {
    public boolean isCircularSentence(String sentence) {
        // My Solution
        /*String[] arr = sentence.split(" ");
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

        return flag;*/

        // Neetcode Solution 1:
        /*for(int i = 0; i < sentence.length(); i++){
            if(sentence.charAt(i) == ' ' && sentence.charAt(i - 1) != sentence.charAt(i + 1)){
                return false;
            }
        }

        return sentence.charAt(0) == sentence.charAt(sentence.length() - 1);*/
        
        // Neetcode Solution 2:
        String[] arr = sentence.split(" ");
        int len = arr.length;

        for(int i = 0; i < len; i++){
            char start = arr[i].charAt(0);
            char end = arr[(i - 1 + len) % len].charAt(arr[(i - 1 + len) % len].length() - 1);

            if(start != end){
                return false;
            }
        }

        return true;
    }
}
