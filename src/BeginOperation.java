public class BeginOperation {
    public static void main(String[] args) {
        int [] arr = {15, 19, 29,10,28};
        int sum = 0;
        double avg = 0;
        int min = arr[0];
        int max = arr[0];
        for(int i =0; i<arr.length; i++){
            sum+=arr[i];
            if(arr[i]<min){
                min=arr[i];
            }
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("The sum of the array is : "+sum);
        avg = sum/arr.length;
        System.out.println("The average of the array is : "+avg);
        System.out.println("The minimum number in the array is :"+min);
        System.out.println("The maximum number in the array is : "+max);

    }
}