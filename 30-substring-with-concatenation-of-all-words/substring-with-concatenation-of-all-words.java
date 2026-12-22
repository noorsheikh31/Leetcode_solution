// import java.util.*;
// class Solution {
//     public List<Integer> findSubstring(String s, String[] words) {
//         List<Integer> result=new ArrayList<>();
//         Vector<String> v=new Vector<>();
//         int length=words[0].length();
//         int totallength=words.length*length;
//         permute(words,0,v);
//         for(int i=0;i<=s.length()-totallength;i++){
//             if(v.contains(s.substring(i,i+totallength))){
//                 result.add(i);
//             }
//         }
//         return result;

//     }
//     void permute(String[] word,int index,Vector<String> v){
//         if(index==word.length-1){
//              StringBuilder sb=new StringBuilder();
//             for(int i=0;i<word.length;i++){
//                sb.append(word[i]);
//             }
//             v.add(sb.toString());
//             return;
//         }
//         for(int j=index;j<word.length;j++){
//             swap(word,index,j);
//             permute(word,index+1,v);
//             swap(word,index,j);
//         }
//     }
//     void swap(String[] words,int i,int j){
//         String temp=words[i];
//         words[i]=words[j];
//         words[j]=temp;
//     }
// }
class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans = new ArrayList<>();

        if (words.length == 0 || s.length() == 0) {
            return ans;
        }

        int wordSize = words[0].length();
        int wordCount = words.length;
        int N = s.length();

        HashMap<String,Integer> originalCount = new HashMap<>();
        for(int i = 0; i<words.length; i++){
            originalCount.put(words[i], originalCount.getOrDefault(words[i],0)+1);
        }

        for(int offset = 0; offset<wordSize; offset++){
            HashMap<String,Integer> currentCount = new HashMap<>();
            int start = offset;
            int count = 0;
            for(int end = offset; end + wordSize <= N; end += wordSize){
                String currWord = s.substring(end, end + wordSize);
                if(originalCount.containsKey(currWord)){
                    currentCount.put(currWord, currentCount.getOrDefault(currWord,0)+1);
                    count++;

                    while(currentCount.get(currWord)>originalCount.get(currWord)){
                        String startWord = s.substring(start,start+wordSize);
                        currentCount.put(startWord, currentCount.get(startWord)-1);
                        start+=wordSize;
                        count--;                        
                    }

                    if(count == wordCount){
                        ans.add(start);
                    }
                    
                }
                else{
                    count = 0;
                    start = end + wordSize;
                    currentCount.clear();
                }
            }

        }
        return ans;
    }
}
