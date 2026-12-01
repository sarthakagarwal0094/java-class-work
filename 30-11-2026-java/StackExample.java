class StackArray{
    private int[] arr;
    private int capacity;
    private int top;

    StackArray(int capacity){
        this.capacity=capacity;
        top=-1;
        this.arr=new int [capacity];
    }

    boolean isFull(){
        return top==capacity-1;
    }

    boolean isEmpty(){
        return top==-1;
    }

    void push(int val){
        if(isFull()){
            System.out.println("Stack Overflow !! can not insert "+val);
            return;
        }
        top++;
        arr[top]=val;
    }

    int pop(){
        if(isEmpty()){
            System.out.println("Under Flow!! No item to pop");
            return -1;
        }
        int val=arr[top];
        top--;
        return val;
    }

    int peek(){
        if(isEmpty()){
            System.out.println("Satck is under flow");
            return -1;
        }
        return arr[top];
    }

    void display(){
        if(isEmpty()){
            System.out.println("Nothig to show");
            return;
        }
        for(int i=top;i>=0;i--){
            System.out.println(arr[i]);
        }
    }

}
public class StackExample {
    public static void main(String[] args) {
        StackArray s = new StackArray(5);
        s.push(10);
        // s.push(20);
        // s.push(30);
        // s.push(40);
        // s.push(50);
        // s.push(60);
        System.out.println("poped item is "+s.pop());
        s.display();
        System.out.println("Top value is-->"+s.peek());
    }


    
}
