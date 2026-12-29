class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        
        for(String str: strs){
            int[] freq = new int[26];
            for(char c: str.toCharArray()){
                freq[c-'a']++;
            }
            String key = Arrays.toString(freq);
            // char[] cArray = str.toCharArray();
            // Arrays.sort(cArray);
            // String key = new String(cArray);
            map.computeIfAbsent(key, k->new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
