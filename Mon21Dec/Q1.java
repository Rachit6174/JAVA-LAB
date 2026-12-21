package Mon21Dec;
import java.util.*;

class MyStack{
    int size, pos;
    int[]arr;
    MyStack(int size){
        this.size = size;
        this.pos = -1;
        arr = new int[size];
    }
    void push(int num){
        if(pos == size-1){
            System.out.println("full");
            return;
        }
        pos++;
        arr[pos] = num;
    }
    int pop(){
        if(pos == -1){
            System.out.println("The Stack is empty");
            return -1;
        }
        int value = arr[pos];
        pos--;
        return value;

    }
    int peek(){
        if(pos == -1){
            System.out.println("The Stack is empty");
            return -1;
        }
        return arr[pos];

    }
    boolean empty(){
        return pos == -1;
    }
}

public class Q1 {
    public static void main(String[]args){
        MyStack st = new MyStack(5);
        st.push(1);
        st.push(2);
        st.push(3);
        System.out.println(st.pop());
        System.out.println(st.peek());
        System.out.println(st.empty());
    }
    
}
