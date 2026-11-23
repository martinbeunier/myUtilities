import static java.util.Collections.swap;

public class Main{
    public static void main(String[] args) {

        double[][] myNumbers = { {1, 2, 3}, {4, 5, 6},{7, 8, 9} };//
        double[][] mask = { {1, 2}, {3, 4},{5,6}};//
        double[][] mask2 = { {1, 2, 3}, {4, 5, 6},{7, 8, 9} };//
        double[][] mask3 = { {1, 2}, {3, 4}};//


        System.out.println(Matrix.getColumnsCount(mask)+" "+Matrix.getRowsCount(mask));
        Matrix.printMatrix(myNumbers);
        System.out.println();
        Matrix.printMatrix(mask);



        System.out.println();
        Matrix.printMatrix(Matrix.multiply(myNumbers,mask));
        System.out.println();
        Matrix.printMatrix(Matrix.add(myNumbers,mask2));
        System.out.println();
        Matrix.printMatrix(Matrix.transposition(mask));
        System.out.println();
        Matrix.printMatrix(Matrix.multiply(mask,3));


        System.out.println(Matrix.determinant(myNumbers));

        System.out.println(Matrix.determinant(mask3));

        System.out.println();

        double[] vector = {1,2,3};
        double[] vector2 = {1,2};
        //{1, 2}, {3, 4},{5,6}};
        Matrix.printMatrix(Matrix.multiplyVA(mask,vector));
       // Matrix.printMatrix(Matrix.multiplyAV(mask,vector));
       // Matrix.printMatrix(Matrix.multiplyVA(mask,vector2));
        Matrix.printMatrix(Matrix.multiplyAV(mask,vector2));

        System.out.println(Utilities.factorial(5));
        System.out.println(Useless.fibonaci(10));

      //  double[][] myNumbers2 = { {1, 2, 3,4} ,{5,6,7,8}, {9,10,11,12} ,{13,14,15,16}};
        double[][] myNumbers2 = {
                {2, 1, 3, 0},                {1, 3, 0, 2},                {0, 2, 4, 1},                {3, 0, 1, 5}
        };
        System.out.println(Matrix.determinant(myNumbers2));

        double[][] myNumbers3 = {
                { 2,  1,  3,  0,  4},
                { 1,  3,  0,  2,  1},
                { 0,  2,  4,  1,  3},
                { 3,  0,  1,  5,  2},
                { 1,  4,  2,  3,  6}
        };
       //
        System.out.println(Matrix.determinant(myNumbers3));

        int[] myNumbers4 = {2,3,2,1,3,4,5,6,8};
        double[] myNumbers5 = {2,3,2,1,3,4,5,6,8};
        System.out.println(Utilities.nextMin(myNumbers4,5));
        System.out.println(Utilities.nextMax(myNumbers4,5));

        Utilities.printArray(Utilities.removeDuplicates(myNumbers4));


        System.out.println(Utilities.median(myNumbers5));
        System.out.println(Utilities.product(myNumbers4));

        System.out.println(Utilities.weightedAverage(myNumbers5,myNumbers5));

        String text = "Ahojk";
        System.out.println(Useless.left(text,2));
        System.out.println(Useless.right(text,3));

        System.out.println(Round.epicRound(93,16));
        System.out.println(Round.epicRound(85,16));
        System.out.println(Round.epicRound(-93,16));
        System.out.println(Round.epicRound(-85,16));
        System.out.println();
        System.out.println(Round.epicRound(-85,0));
        System.out.println();
        System.out.println(Round.epicRound(93.5,16));
        System.out.println(Round.epicRound(85.3,16));
        System.out.println(Round.epicRound(-93.5,16));
        System.out.println(Round.epicRound(-85.3,16));
        System.out.println();
        System.out.println(Round.epicRound(93.5,0.25));
        System.out.println(Round.epicRound(85.3,0.25));
        System.out.println(Round.epicRound(-93.5,0.25));
        System.out.println(Round.epicRound(-85.3,0.25));
        System.out.println();
        System.out.println(Round.epicRound(12, 5));                  // 10
        System.out.println(Round.epicRound(13, 5));                  // 15
        System.out.println();
        System.out.println(Round.epicRound(-12, 5));                 // -10
        System.out.println(Round.epicRound(-13, 5));                 // -15
        System.out.println();
        System.out.println(Round.epicRound(0, 5));                   // 0
        System.out.println(Round.epicRound(5, 5));                   // 5
        System.out.println();
        System.out.println(Round.epicRound(2.5, 5));                 // 0 nebo 5
        System.out.println(Round.epicRound(-2.5, 5));                // -5 nebo 0
        System.out.println();
        System.out.println(Round.epicRound(5, 0));                   // 0 (podle tvé implementace)
        System.out.println(Round.epicRound(5, -2));                  // 6
        System.out.println();
        System.out.println(Round.epicRound(0.3, 0.1));                // 0.3
        System.out.println(Round.epicRound(Double.MAX_VALUE, 0.1));   // extrémní případ

        System.out.println(Round.placesRound(0.9452,1));
        System.out.println(Round.epicRound((double)1/3,0.0001));
        System.out.println(Round.epicRound(595.62,70));


        int[] myNumbers6 = {1,2,3,4,5,6,7,8};
        int[] myNumbers7 = {1,2,3,4,5,6,7,8,9};
        System.out.println("array");
        Utilities.printArray(myNumbers6);
        System.out.println("násobky");
        Utilities.printArray(Utilities.rotateArray(myNumbers6,8));
        Utilities.printArray(Utilities.rotateArray(myNumbers6,16));
        Utilities.printArray(Utilities.rotateArray(myNumbers6,-16));
        Utilities.printArray(Utilities.rotateArray(myNumbers6,0));
        System.out.println("polovina");
        Utilities.printArray(Utilities.rotateArray(myNumbers6,4));
        Utilities.printArray(Utilities.rotateArray(myNumbers6,-4));
        //Utilities.printArray(myNumbers6);
        System.out.println("liché pole");
        Utilities.printArray(Utilities.rotateArray(myNumbers7,4));
        Utilities.printArray(Utilities.rotateArray(myNumbers7,20));
        Utilities.printArray(Utilities.rotateArray(myNumbers7,-1)); //todo opravit
        Utilities.printArray(Utilities.rotateArray(myNumbers7,-10)); //todo opravit

    }

}