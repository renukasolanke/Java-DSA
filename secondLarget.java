package array;

public class SecondLargest {
    public static void main(String[] args) {
        int arr[]={12,45,67,23,89};

        int largest=Integer.MAX_VALUE;
        int secondLarget=Integer.MIN_VALUE;

        for (int i=0;i< arr.length;i++){
            if (arr[i]>largest){
                secondLarget=largest;
                largest=arr[i];
            } else if (arr[i]>secondLarget && arr[i] !=largest) {
                secondLarget=arr[i];
            }
        }
        System.out.println("second Largest="+secondLarget);
    }

}
