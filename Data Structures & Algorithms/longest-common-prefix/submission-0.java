class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder stringBuilder=new StringBuilder();
        String prefix=strs[0];
        int expectedCount=strs.length - 1;
        for (int i=0;i<prefix.length();i++){
            char ch=prefix.charAt(i);
            int count=0;
            for (int j=1;j<strs.length;j++){
                if(i<strs[j].length()  && ch == strs[j].charAt(i))
                    count+=1;
            }
            if(count == expectedCount)
                stringBuilder.append(ch);
            else
                break;
        }
        return stringBuilder.toString();
    }
}