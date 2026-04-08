public class StringUtils {
    static boolean IsEmpty(String s){
        if(s.length()==0 || s==null){
            return true;
        }
        return false;
    }
    static String Capitalise(String s){
        if(IsEmpty(s)){
            return s;
        }
        String words[]=s.split(" ");
        String res="";
        for(String word:words){
            res+=Character.toUpperCase(word.charAt(0))+word.substring(1).toLowerCase()+" ";
        }
        return res.stripTrailing();
    }
    static String Repeat(String s,int times){
        if(IsEmpty(s) || times<=0)return "";
        StringBuilder res=new StringBuilder();
        for (int i=0;i<times;i++){
            res.append(s);
        }
        return res.toString();
    }
    static int CountChar(String s,char c){
        if(IsEmpty(s))return 0;
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==c){
                count++;
            }
        }
        return count;
    }

}
