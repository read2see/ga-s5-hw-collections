import java.util.*;

public class Main {
    public static void main(String[] args) {
        //Nothing in the main method will be tested
    }

    /**
     * Question 1: Find the smallest and largest numbers in an array
     * <p>
     * You are given an array of integers, with at least two values.
     * Find the smallest and largest numbers in the array, and pass them back in an array containing two values,
     * the largest and smallest.
     * <p>
     * You MAY ONLY use arrays, not other collections types (ie Lists).
     * <p>
     * YOU CAN'T USE A SORTING METHOD BUILT INTO JAVA
     *
     * @param array An array of integers with at least two values
     * @return An array of integers with two elements, the largest and smallest from the method parameter
     */
    public static int[] findLargestAndSmallest(int[] array) {

        mergeSort(array, 0, array.length - 1);

        return new int[]{array[0], array[array.length - 1]};

    }


    /**
     * Question 2: Remove duplicates from an array
     * <p>
     * You are given an array of ints that might have duplicates. You must remove any duplicates from the array,
     * and return an array that doesn't contain duplicates. The order of the elements in the original array
     * does not need to be kept the same.
     * <p>
     * You MAY use any collections types you wish, but the method must return an array.
     * <p>
     * Example: [1,4,3,2,1] would return, in any order, [1,2,3,4]
     *
     * @param array An array of ints that may or may not include duplicates
     * @return An array of ints that doesn't contain duplicates.
     */
    public static Object[] removeDuplicatesFromArray(int[] array) {

        HashSet<Integer> uniqueValArray = new HashSet<>();
        for(int value: array){
            uniqueValArray.add(value);
        }

        return uniqueValArray.toArray();
    }

    /**
     * Given an array of integers, return the sum of the two largest values.
     * <p>
     * If the array is empty, return 0.
     * If the array has one value, return that value.
     * <p>
     * YOU CAN'T USE A SORTING METHOD BUILT INTO JAVA
     *
     * @param array An array of integers of any size.
     * @return Sum of the two largest values
     */
    public static int sumOfTwoLargest(int[] array) {
        if(array.length == 0){
            return 0;
        }

        if(array.length == 1){
            return array[0];
        }

        mergeSort(array, 0, array.length - 1);

        return array[array.length - 1] + array[array.length - 2];

    }

    //BONUS QUESTION IS BELOW

    /**
     * BONUS:
     * <p>
     * Given two sorted arrays of integers, return a sorted array of the two original arrays merged together.
     * All valid numbers in these arrays are greater than 0.
     * <p>
     * array1 has enough empty space (represented by the value 0) to hold all valid values from the original two arrays
     * combined. The returned array must be array1 with the new values merged in.
     * <p>
     * For example:
     * array1 = [1,4,7,9,0,0,0]
     * array2 = [1,5,11]
     * returned array = [1,1,4,5,7,9,11]
     * <p>
     * No test cases are provided for this method, you will need to test it on your own.
     *
     * @param array1 Array of sorted integers
     * @param array2 Array of sorted integers
     * @return Array of sorted integers, merged from array1 and array2
     */
    public static int[] mergeSortedArrays(int[] array1, int[] array2) {

        int sortedSectionIndex = array1.length - getSpaceCount(array1) - 1;
        int j = array2.length - 1;
        int tempIndex = array1.length - 1;

        while(j >= 0){
            if (sortedSectionIndex >= 0 && array1[sortedSectionIndex] > array2[j]) {
                array1[tempIndex--] = array1[sortedSectionIndex--];
            } else {
                array1[tempIndex--] = array2[j--];
            }
        }
        return array1;
    }

    public static int getSpaceCount(int[] array){
        int count = 0;

        for(int i = array.length - 1; i >= 0; i--){
            if(array[i] == 0){
                count++;
            }
        }

        return count;
    }

    public static void mergeSort(int[] array, int startIndex, int endIndex){

        if(startIndex < endIndex) {
            int centerIndex = (startIndex + endIndex) / 2;

            mergeSort(array, startIndex, centerIndex);
            mergeSort(array, centerIndex + 1, endIndex);
            merge(array, startIndex, centerIndex, endIndex);
        }

    }

    public static void merge(int[] array, int leftIndex, int centerIndex, int endIndex) {

        int lengthLeftArray = centerIndex - leftIndex + 1;
        int lengthRightArray = endIndex - centerIndex;
        int[] leftSubArray = new int[lengthLeftArray];
        int[] rightSubArray = new int[lengthRightArray];
        int leftPointer = 0;
        int rightPointer = 0;
        int mergedPointer = leftIndex;

        for(int i = 0; i < lengthLeftArray; i++){
            leftSubArray[i] = array[leftIndex + i];
        }

        for(int j = 0; j < lengthRightArray; j++){
            rightSubArray[j] = array[centerIndex + 1 + j];
        }

        while(leftPointer < lengthLeftArray && rightPointer < lengthRightArray){
            if(leftSubArray[leftPointer] <= rightSubArray[rightPointer]){
                array[mergedPointer] = leftSubArray[leftPointer];
                leftPointer++;
            } else {
                array[mergedPointer] = rightSubArray[rightPointer];
                rightPointer++;
            }
            mergedPointer++;
        }

        while( leftPointer < lengthLeftArray) {
            array[mergedPointer] = leftSubArray[leftPointer];
            leftPointer++;
            mergedPointer++;
        }

        while(rightPointer < lengthRightArray) {
            array[mergedPointer] = rightSubArray[rightPointer];
            rightPointer++;
            mergedPointer++;
        }
    }
}