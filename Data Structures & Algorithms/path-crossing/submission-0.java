class Solution {
    public boolean isPathCrossing(String path) {
        int x = 0;
        int y = 0;

        Set<String> pos = new HashSet<>();
        pos.add(x + "," + y);

        for(char c : path.toCharArray()){
            switch(c) {
                case 'N': y++;
                    break;
                case 'S': y--;
                    break;
                case 'E': x++;
                    break;
                case 'W': x--;
                    break;
            }

            if(pos.contains(x + "," + y)){
                return true;
            }

            pos.add(x + "," + y);
        }

        return false;
    }
}