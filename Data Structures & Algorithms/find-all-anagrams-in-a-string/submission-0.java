class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int m = p.length();
        int n = s.length();

        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Character,Integer> map = new HashMap<>();

        if(m > n){
            return ans;
        }
        for(int i=0;i<m;i++){
            char ch = p.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int left = 0;
        for(int right = 0;right<n;right++){
            char ch = s.charAt(right);
            map.put(ch,map.getOrDefault(ch,0)-1);

            while(map.get(ch) < 0){
                char leftChar = s.charAt(left);
                map.put(leftChar,map.get(leftChar)+1);
                left++;
            }
            if(right-left+1 == m){
                ans.add(left);
            }
        }
        return ans;
    }
}
