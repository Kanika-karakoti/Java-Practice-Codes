import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.HashSet;

public class ArrayQuesPart1 {

    //1) Find the average of array elements.....

//    static double getAverage(int[] arr){
//        double sum = 0;
//        for(int i : arr){
//            sum += i; // sum = sum + i;
//        }
//        int size = arr.length;
//        double avg = sum / size;
//        return avg;
//    }
//    public static void main(String[] args){
//        int[] arr = {1,2,3,4};
//        System.out.println(getAverage(arr));
//    }

    //2)Multiply each elements of array by 10....
//    static int[] getMultiply(int[] arr){
//        int size = arr.length;
//        int newSize[] = new int[size];
//
//        for(int i=0; i <size; i++){
//           int element = arr[i];
//           int newElement = element * 10;
//           newSize[i] = newElement;
//        }
//        return newSize;
//    }
//    public static void main(String[] args){
//        int[] arr = {1,2,3,4,5};
//        int ans[] = getMultiply(arr);
//        for(int i : ans){
//            System.out.println(i);
//        }
//    }

    //3)Search for an element in an array{Linear Array}..........
//    static boolean getSearchElement(int[] arr, int target){
//
//        for(int i = 0; i < arr.length; i++){
//            if(arr[i] == target){
//                return true;
//            }
//        }
//        return false;
//    }
//    public static void main(String[] args){
//        int[] arr = {1,2,3,4,5,6};
//        boolean ans = getSearchElement(arr,4);
//        System.out.println(ans);
//    }

    //4)Find the Maximum element in an array............
//    static int maximumElement(int[] arr){
//        int size = arr.length;
//        int max = arr[0];
//        for(int i =0; i< size; i++){
//            if (arr[i] > max) {
//                max = arr[i];
//            }
//        }
//        return max;
//    }
//    public static void main(String[] args){
//        int arr[] = {2,4,6,1,3};
//        System.out.println(maximumElement(arr));
//
//    }

    //5) Retrun sum of +ve and -ve numbers......
//    static int[] getNegativeAndPositiveElementSum(int[] arr){
//        int positive = 0;
//        int negative = 0;

//        for(int i =0; i < arr.length; i++){
//            if(arr[i] > 0){
//                positive = positive + arr[i];
//            }
//            else{
//                negative = negative + arr[i];
//            }
//        }
//        int ans[] = {positive, negative};
//        return ans;
//    }
//    public static void main(String[] args){
//        int[] arr= {2,-8,3,6,-2,-4};
//        int ans[] = getNegativeAndPositiveElementSum(arr);
//        System.out.println("postive sum: "+ ans[0]);
//        System.out.println("negative sum :"+ ans[1]);
//    }

    //6) Count the number of zerors and ones.....
//    static int[] getZeroOnesCount(int[] arr){
//        int zero = 0;
//        int ones = 0;
//
//        for(int i =0; i < arr.length; i++){
//            if(arr[i] == 0){
//                zero++;
//            }
//            else{
//                ones++;
//            }
//        }
//        int ans[] = {zero,ones};
//        return ans;
//    }
//    public static void main(String[] args){
//        int[] arr ={0,1,0,1,1,1,0,0,0,0};
//        int ans[] = getZeroOnesCount(arr);
//        System.out.println("zeros count: "+ ans[0]);
//        System.out.println("ones count: " + ans[1]);
//
//    }

    //7) Find first unsorted elements in array......
//    static int getUnsortedElement(int[] arr){
//        for(int i = 0; i < arr.length; i++){
//            if(arr[i+1] <= arr[i]){
//                return arr[i+1];
//            }
//        }
//        return -1;
//    }
//    public static void main(String[] args){
//        int[] arr= {2,4,6,3,12,1};
//        System.out.println(getUnsortedElement(arr));
//    }

    //8) Shift array element by 1 position....
//    static void shift1Element(int[] arr){
//        //step1 : last value ko store karna h
//        int n = arr.length;;
//        int temp = arr[n-1];
//        //step2: shift all value of array
//        for(int i = n-1; i >0; i--){
//            arr[i] = arr[i-1];
//        }
//        arr[0] = temp;
//    }
//    public static void main(String[] args){
//        int[] arr= {10,20,30,40,50,60};
//        shift1Element(arr);
//        for(int a: arr){
//            System.out.println(a + " ");
//        }
//        System.out.println();
//    }

    //HOMEWORK QUESTIONS HERE FOR PRACTICE:-
    //Q-1) SWAP

//    public static void main(String[] args){
//        int[] arr = {1,2,3,4,5,6};
//        int n = arr.length;
//        for(int i = 0; i <n-1; i +=2){
//            int temp = arr[i];
//            arr[i] = arr[i+1];
//            arr[i+1] = temp;
//        }
//        for(int i =0; i < arr.length;i++){
//            System.out.print(arr[i]);
//        }
//    }

    //Q-2) INTERSECTION [common element only]
//    public static void main(String[] args){
//        int[] arr1 = {1,2,3,4,5};
//        int[] arr2 = {2,5,6,7,8};
//
//        int n = arr1.length;
//        int m = arr2.length;
//
//        for(int i =0; i <n; i++){
//            for(int j =0; j <m; j++){
//                if(arr1[i] == arr2[j]){
//                    System.out.println(arr1[i]);
//                }
//            }
//        }
//    }

    //Q-3) UNION [PRINT ALL NUMBER JUST DOSN'T PRINT SAME NUMBER AGAIN]

//    public static void main(String[] args){
//        int[] arr = {1,2,3,4,5};
//        int[] arr2 = {2,5,6,7,8};
//
//        HashSet<Integer> set = new HashSet<>();
//
//        for(int i =0; i<arr.length; i++){
//            set.add(arr[i]);
//        }
//        for(int j =0; j < arr2.length; j++){
//            set.add(arr2[1]);
//        }
//        System.out.println(set);
//    }

    //or other way to solve this question
//    public static void main(String[] args){
//        int[] arr = {1,2,3,4,5};
//        int[] arr2 = {2,5,6,7,8};
//
//        for(int i =0; i<arr.length; i++){
//            System.out.print(arr[i] + " ");
//        }
//        //check if arr2 has same value as arr or not
//        for(int i =0; i < arr2.length; i++) {
//            boolean found = false;
//
//            for(int j =0; j < arr.length; j++){
//                if(arr2[i] == arr[j]){
//                    found = true;
//                    break;
//                }
//            }
//            if(found == false){
//                System.out.println(arr2[i] + " ");
//            }
//        }
//    }
    //Q-4)ALTERNATE...........
//    public static void main(String[] args){
//        int[] arr = {1,2,3,4,5,6};
//        int n = arr.length;
//        int i = 0;//start
//        int j = n-1;//end
//
//        while(i < j){
//            System.out.println(arr[i]);
//            System.out.println(arr[j]);
//            i++;//value low aage jayega index
//            j--;//aagar value high h toh peecha jayega index
//        }
//        if(i == j){
//            System.out.println(arr[i]);
//
//        }
//    }
    //Q-5)SHIFT ARRAY ELEMENT BU K POSITION.........
//    static void shiftElement(int[] arr){
//      //step1 : last value ko store karna h
//        int n = arr.length;;
//        int temp = arr[n-2];
//        int temp2 = arr[n-1];
//        //step2: shift all value of array
//        for(int i = n-1; i >= 2; i--) {
//            arr[i] = arr[i - 2];
//        }
//        //step 3: put store values at start
//        arr[0] = temp;
//        arr[1] = temp2;
//    }
//
//    public static void main(String[] args){
//        int[] arr= {10,20,30,40,50,60};
//        shiftElement(arr);
//        for(int a: arr){
//            System.out.println(a + " ");
//        }
//        System.out.println();
//    }
}
