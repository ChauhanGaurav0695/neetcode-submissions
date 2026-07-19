class Solution {
    public boolean isPalindrome(String s) {

        StringBuilder sb = new StringBuilder();

      for(int i = 0; i< s.length() ; i++){
        char ch = s.charAt(i);
        if((ch>='A' && ch<='Z')){
            sb.append(Character.toLowerCase(ch));
        }else if (ch>='a' && ch<='z'){
            sb.append(ch);
        }else if (ch>='0' && ch<='9'){
            sb.append(ch);
        }
      }

      String pp = sb.toString();
      int l = 0;
      int r = pp.length()-1;

      while(l<=r ){
        char lc = pp.charAt(l);
        char rc = pp.charAt(r);
        if(lc != rc){
            return false;
        }
        l++;
        r--;
      }
      return true;
    }
}
