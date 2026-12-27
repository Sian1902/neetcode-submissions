class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.equals(t)){
            return true;
        }
        else if(t.length()!= s.length()){
            return false;
        }
        HashMap<Character,Integer> sCoount =new HashMap<Character,Integer>();
        HashMap<Character,Integer> tCoount =new HashMap<Character,Integer>();
        for (char c : s.toCharArray()){
            sCoount.put(c, sCoount.getOrDefault(c,0)+1);
        }
        for (char c : t.toCharArray()){
            tCoount.put(c, tCoount.getOrDefault(c,0)+1);
        }

        return sCoount.equals(tCoount);
    }
}