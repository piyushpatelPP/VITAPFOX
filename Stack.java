package vitapfox;

public class Stack {

        private String[] str;
        private int top;
        private int capacity;
        public Stack(int size){
            str = new String[size];
            top=-1;
            capacity= size;
        }
        private void expandCapacity(){
            int newCapacity=capacity*2;
            String[] newStack=new String[newCapacity];
            for(int i =0;i<=top;i++){
                newStack[i]=str[i];
            }
            str = newStack;
            capacity= newCapacity;
        }
        void push(String value){

            if(top==capacity-1){
                expandCapacity();
            }
            str[++top]=value;
        }
        String pop(){
            if(top==-1){
                System.out.print("Stack UnderFlow");
                return null;
            }
            String n = str[top];
            str[top]=null;
            top--;
            return n;
        }

        String peak(){
            if(top==-1){
                System.out.print("Stack UnderFlow");
                return null;
            }
            return str[top];
        }
        boolean isEmpty(){
            if(top==-1){
                return true;
            }
            else{
                return false;
            }
        }
        void display(){
            if(top==-1){
                System.out.print("Stack is Empty");
                return ;
            }
            for(int i =0;i<=top;i++){
                System.out.print(str[i]+" ");
            }
            System.out.println();
        }
        int getSize(){
            if(top==-1){
                return 0;
            }
            else{
                return top+1;
            }
        }
}



