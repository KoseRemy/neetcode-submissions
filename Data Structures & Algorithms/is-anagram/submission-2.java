class Solution {
    public boolean isAnagram(String s, String t) {
        // If size different -> return
        if (s.length() != t.length()){ return false; }

        // Map chars of 's' and its count
        HashMap<String, Integer> charCount = new HashMap<>();
        for(int  i = 0 ; i < s.length(); i++){
            String c = String.valueOf(s.charAt(i));
            Boolean containsKey = charCount.containsKey(c);
            if(!containsKey){
                 charCount.put(c,1);
            }else{
                int increment = charCount.get(c) + 1;
                charCount.put(c,increment);
            }
        }
        
        // Match to 't' by decreasing count
        for(int  i = 0 ; i < s.length(); i++){
            String c = String.valueOf(t.charAt(i));
    
            if(charCount.containsKey(c) == false){ 
                return false;
            };
            if(charCount.containsKey(c) && (charCount.get(c) > 0)){
                charCount.put( c , charCount.get(c) - 1);
            }else{
                return false;
            }
        }
        return true;
    }
}
