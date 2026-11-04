class TBS extends Thread{
int seats=5;
int seat;

    TBS(int seat){
        this.seat=seat;
    }


    public void run (){
        book(seat);
    }

    public synchronized void book(int seat){

        if(seats>seat){
              for(int i=1;i<=seat;i++){
            seats--;
        }
        System.out.println(getName()+" booked "+seat+"\t"+"Remaiing seats"+seats);
        }else{
            System.out.println("No Seats available");
        }
      

    }
}

class TicketBookingSystem{
    public static void main(String[] args){
        TBS t1=new TBS(3);
        TBS t2=new TBS(2);
        TBS t3=new TBS(2);
        t1.setName("Customer 1");
        t2.setName("Customer 2");
        t3.setName("Customer 3");
        t1.start();
        t2.start();
        t3.start();


    }
}