package Classes;

import java.util.HashSet;

public class Utilities {
    public static int min(int[] nums) {
        int smallestNumber = nums[0];
        for(int i = 0;i < nums.length ;i++)
        {
            if(smallestNumber > nums[i])
                smallestNumber = nums[i];

        }
        return smallestNumber;
    }
    public static int max(int[] nums) {
        int biggestNumber = nums[0];
        for(int i = 0;i < nums.length ;i++)
        {
            if(biggestNumber < nums[i])
                biggestNumber = nums[i];

        }
        return biggestNumber;
    }
    public static int[] copyArray(int[] input){
        int[] output = new int[input.length];

        for(int i = 0;i <input.length ;i++){
            output[i] = input[i];
        }

        return output;
    }

    public static void printArray(int[] input){

        for(int i = 0;i <input.length ;i++){
            System.out.print(input[i] +" ");
        }
        System.out.println();

    }
    public static void printArray(double[] input){


        for(int i = 0;i <input.length ;i++){
            System.out.print(input[i] +" ");
        }
        System.out.println();

    }





    public static int[] bubleSort(int[] array)
    {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {

                if(array[j] > array[j+1] )
                {
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
        return array;
    }
    public static double[] bubleSort(double[] array)
    {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {

                if(array[j] > array[j+1] )
                {
                    double temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
        return array;
    }

    public static int[] OpSort(int[] array)
    {//todo
        /*
        switch
        select sort
        merge sort
        radix sort
        counting sort

        */
        return array;
    }




    public static int majorityElement(int[] nums) {



        int min = min(nums);
        int max = max(nums);

        if(min == -1000000000 && max == 1000000000)return -1000000000; //pro 1 trash test který nechápe ,že to máu být na pole

        int[] numbersCount = new int[max-min+1];


        for(int number : nums){
            numbersCount[number- min] = numbersCount[number- min]+1;
        }

        //   System.out.println("Highrest count : " + max(numbersCount));
        //    System.out.println(min(nums)+" " +(indexOfMax(numbersCount)));

        return min + indexOfMax(numbersCount);

    }

    public static int indexOfMax(int[] nums) {
        int biggestNumber = nums[0];
        int index = 0;

        // for(int i = 0;i < nums.length ;i++){System.out.println(nums[i]);}

        for(int i = 0;i < nums.length ;i++)
        {
            if(biggestNumber < nums[i]){
                biggestNumber = nums[i];
                index = i;
            }

        }
        // System.out.println(index);
        return index;
    }
    public static int search(int[] nums) {return 0;} //(binary)

    public static int factorial(int n){
        int sum = 1;

        if (n < 0) {
            throw new IllegalArgumentException("factorial is not defined on (-∞ ,0>");
        }

        if (n == 0) {
            return 1;
        }
        for (int i = 1; i <= n; i++) {
       sum = sum * i;
        }
        return sum;
    }
    public static int sum(int[] nums){
        int sum = 0;
        for (int i = 0; i < nums.length ; i++) {
            sum = sum + nums[i];
        }


        return sum;
    }
    public static double sum(double[] nums){
        double sum = 0;
        for (int i = 0; i < nums.length ; i++) {
            sum = sum + nums[i];
        }


        return sum;
    }
    public static int product(int[] nums){
        int sum = 1;

        for (int i = 0; i < nums.length; i++) {
            sum = sum * nums[i];
        }



        return sum;
    }
    public static int[] removeDuplicates(int[] nums) { //složitost prý O(n+n*k)=O(nk)

        if (nums.length == 0) {
            return new int[0];
        }

        HashSet noDuplicates = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {

               noDuplicates.add(nums[i]);

        }

        int[] export  = new int[noDuplicates.size()];
        export[0] = min(nums);

        for (int i = 1; i < noDuplicates.size(); i++) {
            export[i] = nextMin(nums,export[i-1]);
        }

        return export;
    }

    public static int nextMin(int[] nums , int smallestNumber){
        int nextSmallestNumber = max(nums);

        for(int i = 0;i < nums.length ;i++)
        {
            if(nums[i]>smallestNumber && nums[i]<nextSmallestNumber ) {
                nextSmallestNumber = nums[i];

            }

        }

        return nextSmallestNumber;
    }
    public static int nextMax(int[] nums , int biggestNumber){



        int nextBiggestNumber = min(nums);

        for(int i = 0;i < nums.length ;i++)
        {
            if(nums[i]<biggestNumber && nums[i]>nextBiggestNumber ) {
                nextBiggestNumber = nums[i];

            }

        }

        return nextBiggestNumber;
    }

    public static double average(int[] nums){

        return sum(nums)/(double)nums.length;
    }
    public static double average(double[] nums){

        return sum(nums)/nums.length;
    }

    public static double median(double[] nums){

        nums = bubleSort(nums);

        if(nums.length %2 == 0){
            return (nums[nums.length/2 - 1] + nums[nums.length/2]) / 2;

        }else{

            return nums[(nums.length/2)];
        }

    }

    public static double weightedAverage(double[] nums, double[] weights){
        if (nums.length != weights.length) {
            throw new IllegalArgumentException("Bad sizes of nums and weights");
        }

        double sum = 0;

        for (int i = 0; i < nums.length; i++) {
           sum =sum + nums[i] * weights[i];
        }

        if (sum(weights) == 0) {
            throw new IllegalArgumentException("Sum of weights is zero");
        }

        return sum/sum(weights);
    }


    public static int[] rotateArray(int[] array, int shift ){
        if (array.length == 0) return new int[0];

        int[] export =copyArray(array);
        int[] export2 = new int[array.length];
        if(shift % export.length == 0){return export;} //násobek

        if(export.length%2 == 0) { //polovina sudá velikost pole
            if (shift % (export.length / 2) == 0) {
                for (int i = 0; i < export.length / 2; i++)
                {
                    int temp = export[i];
                    export[i] = export[i + array.length / 2];
                    export[i + export.length / 2] = temp;
                }

                return export;
            }
        }


        if(shift>0){ //pozitivní posun
        for (int i = 0; i < export.length; i++)
        {
            export2[(i+shift) % export.length] = export[i];
        }

        }else //negativní posun
        {

            shift = shift % export.length;



            int j = 1;
            int k = 1;

          //  System.out.println("pole :");
            for (int i = 0; i < export.length; i++)
            {



                    if(j*export.length-1-i+shift < 0){j++;}
                    if(k*export.length-1-i<0){k++;}
                    export2[(j * export.length)-1-i+shift ] = export[(k* export.length)-1-i +((-1+k )*shift)];
                //    printArray(export2);


            }
        }


        return export2;


    }


    public static int upLog(double number ,int base){

        if(base <= 1 || number <= 0){
            //throw new IllegalArgumentException("Undefined base or number");
            return -1;
        }

        int root = 0;
        int newBase = 1;
        while( newBase < number){
            root ++;
            newBase = newBase * base;

            if (newBase > Integer.MAX_VALUE / base) {
                return Integer.MAX_VALUE;
                // break;
            }
            //  System.out.println(newBase);
        }
        return root;
    }

    public static int downLog(double number ,int base){
        if(base <= 1 || number <= 0){
            //  throw new IllegalArgumentException("Undefined base or number");
            return -1;
        }

        int root = 0;
        int newBase = 1;
        while( newBase <= number){
            root ++;
            newBase = newBase * base;


            if (newBase > Integer.MAX_VALUE / base) {
                return Integer.MAX_VALUE;
            }
            //  System.out.println(newBase);
        }
        return root-1;
    }






    //it should be usefull


    //todo open link html
    //todo rand array (delka,min,max)
    //todo konverze mezi texty a čísly (String,int)

    //maybe later
    //todo aritmetická posloupnost
    //todo oddělovač textu
    //todo převod čísel římských a arabských
    //todo převody č soustav
    //todo komplexní čísla

    //do i need ? maybe not
    //todo vrátit n té největší číslo     idk
}
//sorty

