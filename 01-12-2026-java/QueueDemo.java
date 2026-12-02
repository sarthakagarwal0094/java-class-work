public class QueueDemo {
    private int capacity,rear,front;
    private int[] arr;
    QueueDemo(int capacity){
        this.capacity=capacity;
        rear=-1;
        front=0;
        arr=new int[capacity];
    }   
    boolean isFull(){
        return rear==capacity-1;
    }
    boolean isEmpty(){
        return front>rear;
    }
    void enQueue(int value){
        if(isFull()){
            System.out.println("OverFlow, can not add value :"+value);
            return;
        }
        rear++;
        arr[rear]=value;
    }
    int deQueue(){
        if(isEmpty()){
            System.out.println("Under Flow, can not remove element");
            return -1;
        }
        int value=arr[front];
        front++;
        return value;
    }
    void display()
    {
        if(isEmpty()){
            System.out.println("Under Flow, Queue is empty nothing to show");
            return;
        }
        for(int i=front;i<=rear;i++){
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args) {
        QueueDemo q= new QueueDemo(5);
        q.enQueue(10);
        q.enQueue(20);
        q.enQueue(30);
        q.enQueue(40);
        q.enQueue(50);
        q.display();        
    }
}
