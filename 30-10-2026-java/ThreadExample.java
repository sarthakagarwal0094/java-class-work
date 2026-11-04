class Account1 implements Runnable{
    int balance=5000;
    public void run(){
        withdraw(3000);
    }

    public synchronized void withdraw (int amount){
        if(balance >=amount){
            balance -=amount;
            System.out.println(Thread.currentThread().getName()+" withdraw completed. Final balance is : "+balance);
        }else{
            System.out.println("Insufficinet "+balance);
        }
    }
}

class ThreadExample{
    public static void main(String[] args){
        Account1 a= new Account1();
        Thread t1=new Thread(a,"Person 1");
        Thread t2=new Thread(a,"Person 2");
        t1.start();
        t2.start();
    }
}