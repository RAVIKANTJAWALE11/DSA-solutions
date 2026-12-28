class Solution {
    public List<String> powerSet(String s) {
        // Code here
        List<String> res = new ArrayList<>();
        str(s,"",res,0);
        res.sort(null);
        return res ; 
    }
    public void str(String s, String temp , List<String>res , int i){
        if(i==s.length()){
            res.add(temp);
            return;
        }
        char ch = s.charAt(i);
        str(s,temp,res,i+1);
        str(s,temp+ch,res,i+1);
    }
}