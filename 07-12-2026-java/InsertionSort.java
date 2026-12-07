public class InsertionSort {

    public static void InsertionSort(int arr[]){
        for(int i=1;i<arr.length;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;

        }
    }

    public static void display(int arr[]){
        for(int i:arr){
            System.out.print(i+"\t");
        }
    }
    public static void main(String[] args) {
        int arr[]={30,40,10,20,50};
        InsertionSort(arr);
        display(arr);

    }
    
}
