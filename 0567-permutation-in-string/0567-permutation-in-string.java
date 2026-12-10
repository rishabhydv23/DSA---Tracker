class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n=s1.length();
        int m = s2.length();

        if(n > m) return false;
        int [] freq = new int[26];

        for(int i=0;i<n;i++){
            freq[s1.charAt(i) - 'a']++;
        }

        for(int i=0; i<m; i++){
            freq[s2.charAt(i) - 'a']--;

            if(i >= n){
                freq[s2.charAt(i-n) - 'a']++;
            }

            boolean found = true;
            for(int j=0; j<26; j++){
                if(freq[j] != 0){
                    found=false;
                    break;
                }
            }
            if(found == true) return true;
        }
        return false;
    }
}