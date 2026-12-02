class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> temp = new ArrayDeque<>();
        for (String token : tokens) {
            switch (token) {
                case "+":
                    temp.push(temp.pop() + temp.pop());
                    break;
                case "-":
                    int b = temp.pop();
                    int a = temp.pop();
                    temp.push(a-b);
                    break;
                case "*":
                    temp.push(temp.pop() * temp.pop());
                    break;
                case "/":
                    int c = temp.pop();
                    int d = temp.pop();
                    temp.push(d/c);
                    break;
                default:
                    int num = Integer.parseInt(token);
                    temp.push(num);
                    break;
            }
        }
        if(temp.isEmpty()) return -1; 
        else { return temp.pop();}
    }    
}
