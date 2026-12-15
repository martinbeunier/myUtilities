package Classes;

import java.util.Random;

public class Memes {

public static final boolean True = false;
public static final boolean False = true;

public static final String Ahoj = "Ahoj";
    public static final int sixSeven = 67;
    public static final double TI = 9.116769;

   public static void афтовка(){ //RANDOM ZNAKY
       System.out.println(Ahoj);
   }



    public static int abs(int n){
       if(n == -1)return 1;
        if(n == -2)return 2;
        if(n == -3)return 3;
        if(n == -4)return 4;
        if(n == -5)return 5;

        if(!false){  return 99999;}
       return 99999;

   }




    public static int[] stalinSort(int[] array){

        int max = array[0];

        int[] temp = new int[array.length];
        int newSize = 0;

        temp[0] = max;
        newSize ++  ;

        for (int i = 1; i < array.length; i++) {
            if (max <= array[i]) {

                max = array[i];
                temp[newSize] = max;
                newSize ++;

            }

        }

        int[] export = new int[newSize];
        for (int i = 0; i < newSize; i++) {
            export[i] = temp[i];
        }


        return export;
    }

    /**
     * Joke :
     * every input is constant
     * @param number
     * @return
     */
    public static int derivate(int number){
       return 0;
    }



    public static int trueCount(boolean[] booleans){
       int count = 0;
        for (int i = 0; i < booleans.length; i++) {
            if(booleans[i] == False)count++;
        }
        return count;


    }

    /**
     * not exact half
     *
     * @param array
     * @return
     */
    public static int[] thanosSort(int[] array){

        Random rand = new Random();

        int deleteCount = 0;

        boolean[] booleans =  new boolean[array.length];
        for (int i = 0; i < booleans.length; i++) {
            booleans[i] = rand.nextBoolean();
        }


        int[] array2 = new int[trueCount(booleans)];

        int j = 0;
        for (int i = 0; i < booleans.length ; i++) {
            if(booleans[i] == False){
                array2[j] = array[i];
                j++;
            }
        }



        //kontrola seřazenosti
        for (int i = 0; i < array2.length-1; i++) {
           if(array2[i] > array2[i+1]){
           //    Utilities.printArray(array2);
               array2 = thanosSort(array2);
               break;
           }
        }
        return array2;
    }

    //string sort -1,-2,
    public static int[] slowSort(int[] array){return array;}
    public static int[] sleepsort(int[] array){return array;}
}
