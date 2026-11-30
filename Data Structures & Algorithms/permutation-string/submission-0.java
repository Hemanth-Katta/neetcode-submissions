class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int freq1[] = new int[26];
        int freq2[] = new int[26];
        int left = 0;
       
        int n1 = s1.length(), n2 = s2.length();

        if(n1 > n2) return false;

        for(int i=0; i<n1; i++){
            freq1[s1.charAt(i) - 'a']++;
            freq2[s2.charAt(i) - 'a']++;
        }
         int right = n1 - 1;
        while(right < n2) {
            if(Arrays.equals(freq1, freq2)) {
                return true;
            }

            if(right == n2-1) break;

            freq2[s2.charAt(left) - 'a']--;
            right++;
            freq2[s2.charAt(right) - 'a']++;
            left++;
        }

        return false;
        
    }
}
