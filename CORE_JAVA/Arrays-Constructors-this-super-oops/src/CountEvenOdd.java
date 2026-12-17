public class CountEvenOdd {
    public static void main(String[] args) {
        int arr[] ={10, 23, 30, 5, 7, 47};
        int evencount =0;
        int oddcount =0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]%2==0){
                evencount+=1;
            }
            else{
                oddcount+=1;
            }
        }
        System.out.println("Even:" + evencount);
        System.out.println("Odd:" + oddcount);


    }
}
