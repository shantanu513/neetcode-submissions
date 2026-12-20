class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> freqMap=new HashMap<>();

        for (int i=0;i<strs.length;i++){
            String hash=createHash(strs[i]);
            List<String> str;
            if (freqMap.containsKey(hash)){
                str=freqMap.get(hash);
            }else{
                str=new ArrayList<>();
            }
            str.add(strs[i]);
            freqMap.put(hash,str);
        }

        return new ArrayList<>(freqMap.values());
    }

    public static String createHash(String str){
        int[] freqArr=new int[26];
        StringBuilder stringBuilder=new StringBuilder();
        for (int i=0;i<str.length();i++){
            freqArr[str.charAt(i) - 'a']+=1;
        }
        for (int j : freqArr) {
            stringBuilder.append(j).append("#");
        }
        return stringBuilder.toString();
    }
}

