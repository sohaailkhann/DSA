class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mp=new HashMap<>();
        for(String s: strs){
            char[] ch=s.toCharArray();
            Arrays.sort(ch);
            String n=new String(ch);
            mp.putIfAbsent(n,new ArrayList<>());
            mp.get(n).add(s);
        }
        return new ArrayList<>(mp.values());
    }
}
