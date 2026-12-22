class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] splited=path.split("/");

        for( String word:splited){
            if( word.equals("") || word.equals(".")){
                continue;
            }
            if(word.equals("..")){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
            else{
                stack.push(word);
            }
        }

        String finalans="";
        for(String s:stack){
            finalans+="/"+s;
        }
        
        if (finalans.equals("")){
            return "/";
        }
    return finalans;
    }
}