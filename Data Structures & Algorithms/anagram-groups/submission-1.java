class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<List<Integer>, List<String>> anagrams = new HashMap<>();
       for(int i = 0; i < strs.length; i++){
            List<Integer> letters = new ArrayList<>();
        for(int k = 0; k < 26; k++){
            letters.add(0);
        }
        for(int j = 0; j < strs[i].length(); j++){
            int index = strs[i].charAt(j) - 'a';
            letters.set(index, letters.get(index) + 1); 
        }
        if(anagrams.containsKey(letters)){
            anagrams.get(letters).add(strs[i]);
        }
        else{
            List<String> words = new ArrayList<>();
            words.add(strs[i]);
            anagrams.put(letters, words);
        }
       }
       List<List<String>> wordList = new ArrayList<>(anagrams.values());
        return wordList;
    }
}
