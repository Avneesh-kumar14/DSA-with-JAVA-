public class swapnumbers {
    public static int revers(int numbers[]) {
int start =0 , end= numbers.length-1;
while(start<end){
    int temp=numbers[end];
    numbers[end] =numbers[start];
    numbers[start] = temp;
  start ++;
  end--;


}
        
   
    return-1; 
 }
    public static void main(String[] args) {
        int numbers [] ={3,4,5,6,7,8,9};
          revers(numbers);
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]+" ");


        }
     System.out.println();
    
    
}
}