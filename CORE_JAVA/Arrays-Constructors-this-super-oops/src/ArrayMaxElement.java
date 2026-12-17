public class ArrayMaxElement {
    public static void main(String[] args) {
        int arr[] = {12, 45, 23, 67, 34};
        int max = 0;
        for(int i=0; i<arr.length; i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println("Maximum array element:" + max);
    }
}
