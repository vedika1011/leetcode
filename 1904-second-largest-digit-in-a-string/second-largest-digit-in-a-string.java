class Solution {
    public int secondHighest(String s) {
        HashSet<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                set.add(s.charAt(i));
            }
        }
        if(set.isEmpty()) return -1;
        char max=Collections.max(set);
        set.remove(max);
        if(set.isEmpty()) return -1;
        return Collections.max(set) - '0';

    }
}