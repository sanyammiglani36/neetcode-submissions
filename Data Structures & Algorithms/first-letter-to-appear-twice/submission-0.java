class Solution {
    public char repeatedCharacter(String s) {
        int n = s.length();
        HashMap<Character,Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);

            if(map.get(ch) == 2){
                return ch;
            }
        }
        return ' ';
    }
}
