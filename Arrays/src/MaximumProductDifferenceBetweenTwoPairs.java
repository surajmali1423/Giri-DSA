import java.util.Arrays;

public class MaximumProductDifferenceBetweenTwoPairs {

    public static int MaxProduct2(int [] arr ){
          int FirstSmall = Integer.MAX_VALUE;
          int SecondSmall = Integer.MAX_VALUE;

          int FirstMax = Integer.MIN_VALUE;
          int SecondMAx = Integer.MAX_VALUE;


          for(int n : arr){
               if(n < FirstSmall){
                  SecondSmall = FirstSmall;
                  FirstSmall = n;
              }else if(n < SecondSmall) SecondSmall = n;


              if(n > FirstMax){
                  SecondMAx = FirstMax;
                  FirstMax = n;
              }else if(n > SecondMAx) SecondMAx = n;
          }

          return ((FirstMax * SecondMAx) - (FirstSmall * SecondSmall));
    }

    public static int MaxProductDiff(int [] arr) {
        Arrays.sort(arr);

        return ((arr[arr.length - 1] * arr[arr.length - 2]) - (arr[0] * arr[1]));
    }

    public static void main(String[] args) {
           int [] arr = {5,6,2,7,4};

        System.out.println(MaxProduct2(arr));
//        System.out.println(MaxProduct2(arr));
    }
}
