class Solution {
    public int lengthLongestPath(String input) {
        //note: '\t' counted as a single character in string
        
        Stack<Integer> stack = new Stack<>();               //stack containes cumulative lengths of every level
        stack.push(0);                                      // initial lenth of directory
        
        int maxLen = 0;
        for(String str: input.split("\n")) {
            int level = str.lastIndexOf("\t")+1;            //number of tab
            while(level+1 < stack.size()) {                 //go to previous directorry
                stack.pop();  
            }      
            
            int currLen = stack.peek()+str.length()-level+1;        //remove number of '\t', add '/'
            stack.push(currLen);
            if(str.indexOf('.') != -1) {                    //containes file with .extention
                maxLen = Math.max(maxLen, currLen-1);       //file level added an extra '/', thats why subtracted 1
            }
        }
        
        //System.out.println("\t".length());                  //length of tab('\t') is 1
        
        return maxLen;
    }
}