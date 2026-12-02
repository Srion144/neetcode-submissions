class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n = strs.length;
        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> map= new HashMap<>();

        for(int i=0; i<n; i++){
            String s = strs[i];
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String temp = new String(arr);

            map.putIfAbsent(temp, new ArrayList<>());
            map.get(temp).add(s);
        }
        for(List<String> it: map.values()){
            result.add(it);
        }
        return result;
    }
}
