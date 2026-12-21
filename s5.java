class s5 {
    public int calPoints(String[] opt) {
       Stack<Integer> stack=new Stack<>();
       for(String op:opt){
            
           if(op.equals("C")){
                stack.pop();
           }
           else if(op.equals("D")){
            stack.push(stack.peek()*2);
           }
           else if(op.equals("+")){
                int a=stack.pop();
                int b=stack.peek();
                stack.push(a);
                stack.push(a+b);
           }
           else{
            stack.push(Integer.parseInt(op));
           }
       }
       int sum=0;
       while(!stack.empty()){
        sum+=stack.pop();
       }
       return sum;

       
      
    }
}