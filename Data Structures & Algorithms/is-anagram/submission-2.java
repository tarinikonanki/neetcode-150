class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> sLetters = new HashMap<>();
        HashMap<Character, Integer> tLetters = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            if(tLetters.containsKey(t.charAt(i))){
                tLetters.put(t.charAt(i), tLetters.get(t.charAt(i)) + 1);
            }
            else{
                tLetters.put(t.charAt(i), 1);
            }
            if(sLetters.containsKey(s.charAt(i))){
                sLetters.put(s.charAt(i), sLetters.get(s.charAt(i)) + 1);
            }
            else{
                sLetters.put(s.charAt(i), 1);
            }
        }

        for(int i = 0; i < s.length(); i++){
            if(!sLetters.get(s.charAt(i)).equals(tLetters.get(s.charAt(i)))){
                return false;
            }
        }
        return true;
    }
}
