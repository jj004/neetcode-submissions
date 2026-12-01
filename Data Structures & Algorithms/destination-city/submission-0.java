class Solution {
    public String destCity(List<List<String>> paths) {
        if(paths.size() == 1){
            return paths.get(0).get(1);
        }

        Map<String, String> m = new HashMap<>();

        for(List<String> data : paths){
            m.put(data.get(0), data.get(1));
        }

        String city = paths.get(0).get(0);
        while(m.containsKey(city)){
            city = m.get(city);
        }

        return city;
    }
}
