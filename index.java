public class index {
    public static int findlarg( int arr[]) {
        int largestno = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(largestno<arr[i]){
                largestno=arr[i];
            }
        }
        return largestno ;
    }
   public static void main(String[] args) {
    int arr[]={2,4,6,8,24};
    System.out.println(findlarg(arr));
   }

    

}
