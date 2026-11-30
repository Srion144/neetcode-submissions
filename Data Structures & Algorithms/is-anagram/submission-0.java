class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0; i<t.length(); i++){
            if(!map.containsKey(t.charAt(i))) return false;
            int val = map.get(t.charAt(i));
            if((val-1)==0) map.remove(t.charAt(i));
            else map.put(t.charAt(i), val - 1);
        }
        return true;


    }
}
