class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map= new HashMap<>();
        for(String str: strs){
            char[] temp= str.toCharArray();
            Arrays.sort(temp);
            String tempStr= new String(temp);
            if(map.containsKey(tempStr)){
                map.get(tempStr).add(str);
            }else{
                List<String> ls= new ArrayList<>();
                ls.add(str);
                map.put(tempStr,ls);
            }
        }
        return new ArrayList<>(map.values());
    }
}
