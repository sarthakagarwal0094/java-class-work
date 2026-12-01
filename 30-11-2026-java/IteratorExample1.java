import java.util.*;
class IteratorExample1{
    public static void main(String[] args) {
        List<Integer> l= new ArrayList<>();
        l.add(10);
        l.add(11);
        l.add(20);
        l.add(30);
        l.add(33);
        l.add(40);
        l.add(50);
        l.add(79);
        l.add(101);
        

        Iterator<Integer> it=l.iterator();
        while(it.hasNext()){
            int n=it.next();
            if(n%2!=0){
                it.remove();
            }
            
        }

        System.out.println(l);

    }
}