package array;

public class PositiveNegative {

    public static void main(String[] args) {

        int arr[] = {-2, 4, -5, 7, 9, -1};

        int positive = 0;
        int negative = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] >= 0)
                positive++;
            else
                negative++;
        }

        System.out.println("Positive = " + positive);
        System.out.println("Negative = " + negative);
    }
}
