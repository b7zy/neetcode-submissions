class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        ArrayList<List<String>> result = new ArrayList<List<String>>();
        /*
        HashMap<Integer, List<String>> sort = new HashMap<>;
        for(int i = 0; i < strs.length(); i++) { //cycles through every string
            if(sort.containsValue(strs[i].length())) {
                sort.get(strs[i].length()).add(strs[i]);
            } else {
                List<String> list = new List<>;
                list.add(strs[i]);
                sort.put(strs[i].length(), list);
            }
        }
        Set<Integer> s = new Set<>;
        Int[] lengths = s.toArray();
        for(int i = 0; i < lengths.length(); i++) { //
            
        }
        */
        HashMap<HashMap<Character, Integer>, ArrayList<String>> checkForAnagram = new HashMap<>();
        for(int i = 0; i < strs.length; i++) {
            HashMap<Character, Integer> isAnagram = new HashMap<>();
            for(int j = 0; j < strs[i].length(); j++) {
                isAnagram.put(strs[i].charAt(j), isAnagram.getOrDefault(strs[i].charAt(j), 0) + 1);
            }
            if(!checkForAnagram.containsKey(isAnagram)) {
                ArrayList<String> liste = new ArrayList<>();
                liste.add(strs[i]);
                checkForAnagram.put(isAnagram, liste);
                result.add(liste);
            } else {
                ArrayList<String> liste = checkForAnagram.get(isAnagram);
                liste.add(strs[i]);
                result.set(result.indexOf(checkForAnagram.get(isAnagram)), liste);
            }
        }
        return result;
    }
}
