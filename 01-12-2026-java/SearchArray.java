public class SearchArray {
    public static int linearSearch(int arr[],int key){
        int idx=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                idx= i;
            }
        }       
       return idx; 
    }
    public static void main(String[] args) {
        int arr[]={10,30,40,50,60,70,20};
         if(linearSearch(arr, 10)!=-1){
            System.out.println(20+" elemnt found at "+linearSearch(arr, 20)+" index");
        }else{
            System.out.println(20+" elemnt not found at");
        }   
    }    
}
