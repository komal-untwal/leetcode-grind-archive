class Solution {
    public String decodeString(String s) {
        Deque<Integer> count = new ArrayDeque<>();
        Deque<StringBuilder> stack = new ArrayDeque<>();
        int n = 0;
        StringBuilder sb = new StringBuilder();

        for(char c: s.toCharArray()){
            if(Character.isDigit(c)){
                n = n * 10 + (c - '0');
            }else if(c == '['){
                count.push(n);
                n = 0;
                stack.push(sb);
                sb = new StringBuilder();
            }else if(c == ']'){
                int k = count.pop();
                StringBuilder temp = sb;
                sb = stack.pop();
                while(k-- > 0){
                    sb.append(temp);
                }
            }else{
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
