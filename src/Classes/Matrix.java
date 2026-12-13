package Classes;

public class Matrix {

    //region basic methods
    public static int getColumnsCount(double[][] matrix){
        return matrix[0].length;
    }
    public static int getRowsCount(double[][] matrix){
        return matrix.length;
    }
    public static int getColumnsCount(int[][] matrix){
        return matrix[0].length;
    }
    public static int getRowsCount(int[][] matrix){
        return matrix.length;
    }

public static double[][]copyMatrix(double[][] matrix) {
    double[][] export = new double[getRowsCount(matrix)][getColumnsCount(matrix)]  ;
    for (int row = 0; row < getRowsCount(matrix) ; row++) {
        for (int col = 0; col < getColumnsCount(matrix) ; col++) {
            export[row][col] = matrix[row][col];
        }

    }



        return export;
}

    public static void printMatrix(double[][] matrix) {
        for (int row = 0; row < getRowsCount(matrix) ; row++) {
            for (int col = 0; col < getColumnsCount(matrix) ; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }

        System.out.println();

    }
//endregion

//region matrix matrix

    /**
     * A * B
     *
     * @param a
     * @param b
     * @return
     */
    public static double[][]multiply(double[][] a ,double[][] b){

        if (getColumnsCount(a) != getRowsCount(b)) {
            throw new IllegalArgumentException("Bad sizes of matrices");
        }


        double[][] export = new double[getRowsCount(a)][getColumnsCount(b)]  ;

        for (int row = 0; row < getRowsCount(a) ; row++) {
            for (int col = 0; col < getColumnsCount(b) ; col++) {


                for (int i = 0; i < getColumnsCount(a); i++) {
                    export[row][col] = export[row][col] + a[row][i] * b[i][col];
                }

            }
        }
        return export;
    }

    public static int[][]multiply(int[][] a ,int[][] b){

        if (getColumnsCount(a) != getRowsCount(b)) {
            throw new IllegalArgumentException("Bad sizes of matrices");
        }


        int[][] export = new int[getRowsCount(a)][getColumnsCount(b)]  ;

        for (int row = 0; row < getRowsCount(a) ; row++) {
            for (int col = 0; col < getColumnsCount(b) ; col++) {


                for (int i = 0; i < getColumnsCount(a); i++) {
                    export[row][col] = export[row][col] + a[row][i] * b[i][col];
                }

            }
        }
        return export;
    }

    public static double[][]add(double[][] a ,double[][] b){


        if (getRowsCount(a) != getRowsCount(b) || getColumnsCount(a) != getColumnsCount(b)) {
            throw new IllegalArgumentException("Bad sizes of matrices");
        }

        double[][] export = copyMatrix(a) ;

        for (int row = 0; row < getRowsCount(a) ; row++) {
            for (int col = 0; col < getColumnsCount(b) ; col++) {

                export[row][col] = a[row][col] + b[row][col];

            }
        }
        return export;
    }

    public static double[][]subtract(double[][] a ,double[][] b){


        if (getRowsCount(a) != getRowsCount(b) || getColumnsCount(a) != getColumnsCount(b)){
            throw new IllegalArgumentException("Bad sizes of matrices");
        }

        double[][] export = copyMatrix(a) ;

        for (int row = 0; row < getRowsCount(a) ; row++) {
            for (int col = 0; col < getColumnsCount(b) ; col++) {

                export[row][col] = a[row][col] - b[row][col];

            }
        }
        return export;
    }

    //endregion
    //region matrix scalar

    public static double[][] divide(double[][] matrix, double number) {

        if (number == 0) {
            throw new ArithmeticException("Division by zero");
        }

        double[][] export = copyMatrix(matrix);

        for (int row = 0; row < getRowsCount(matrix); row++) {
            for (int col = 0; col < getColumnsCount(matrix); col++) {
                export[row][col] = matrix[row][col] / number;
            }
        }

        return export;
    }



    public static double[][]multiply( double[][] matrix,double number ){


      double[][] export = copyMatrix(matrix) ;

        for (int row = 0; row < getRowsCount(matrix) ; row++) {
            for (int col = 0; col < getColumnsCount(matrix) ; col++) {

                export[row][col] = matrix[row][col] * number;

            }
        }
        return export;
    }



    //endregion
    //region matrix vector

    /**
     * v * A
     *
     * @param a
     * @param v
     * @return
     */
    public static double[][]multiplyVA(double[][] a ,double[] v){

        if (v.length != a.length) {
            throw new IllegalArgumentException("Bad sizes of matrix and vector");
        }



        double[][] newV = new double[1][v.length];
            for (int i = 0; i < v.length; i++) {
                newV[0][i] = v[i]; //cols
            }



        return multiply(newV,a);
    }



    /**
     * A * v
     *
     * @param a
     * @param v
     * @return
     */
    public static double[][]multiplyAV(double[][] a ,double[] v){

        if (v.length != a[0].length) {
            throw new IllegalArgumentException("Bad sizes of matrix and vector");
        }



        double[][] newV = new double[v.length][1];
        for (int i = 0; i < v.length; i++) {
            newV[i][0] = v[i]; //rows
        }






        return multiply(a,newV);
    }

    public static double[] multiplyVAexact(double[][] a, double[] v) {

        if (v.length != a.length) {
            throw new IllegalArgumentException("Bad sizes of matrix and vector");
        }

        double[][] result = multiply(new double[][]{v}, a);

        return result[0];
    }
    //endregion




    //region determinant parts
    public static double  determinant22(double[][] matrix){
        return matrix[0][0] * matrix[1][1] - matrix[1][0] * matrix[0][1];
    }

   public static double  determinant33(double[][] matrix){
        return  matrix[0][0] * matrix[1][1] * matrix[2][2] +
                matrix[1][0] * matrix[2][1] * matrix[0][2] +
                matrix[2][0] * matrix[0][1] * matrix[1][2] -
                matrix[0][0] * matrix[1][2] * matrix[2][1] -
                matrix[0][1] * matrix[1][0] * matrix[2][2] -
                matrix[0][2] * matrix[1][1] * matrix[2][0] ;
    }

    public static double determinant (double[][] matrix){

        if (getColumnsCount(matrix) != getRowsCount(matrix)) {
            throw new IllegalArgumentException("Bad sizes of matrix");
        }
        if (getColumnsCount(matrix)  == 1) {
            return matrix[0][0];
        }
        if(getColumnsCount(matrix) == 2){return determinant22(matrix);}
        if(getColumnsCount(matrix) == 3){return determinant33(matrix);}
        if(getColumnsCount(matrix) >= 4){

            double det =0;
            for (int j = 0; j < getColumnsCount(matrix); j++) {

                double[][] newV = new double[getColumnsCount(matrix)-1][getColumnsCount(matrix)-1];


                    for (int row = 0; row < getRowsCount(newV) ; row++) {
                        for (int col = 0; col < getColumnsCount(newV) ; col++) {
                            int dRow =1;
                            int dCol =0;





                            if (j <= col) {
                                dCol = 1;
                            }


                            newV[row][col] = matrix[row+dRow][col+dCol];

                        }
                    }
              //  printMatrix(newV);





                if (j % 2 == 0) {
                    det = det + matrix[0][j] * determinant(newV);
                } else {
                    det = det - matrix[0][j] * determinant(newV);
                }

            }



           return det;
        }





        return 0;
    }
    //endregion




    public static double[][] transposition (double[][] matrix){

        double[][] export = new double[getColumnsCount(matrix)][  getRowsCount(matrix)]  ;

        for (int row = 0; row < getRowsCount(matrix) ; row++) {
            for (int col = 0; col < getColumnsCount(matrix) ; col++) {
                export[col][row] =  matrix[row][col];
            }

        }

        return export;



    }
    public int[][] transposition(int[][] matrix) {
        int[][] export = new int[getColumnsCount(matrix)][  getRowsCount(matrix)]  ;

        for (int row = 0; row < getRowsCount(matrix) ; row++) {
            for (int col = 0; col < getColumnsCount(matrix) ; col++) {
                export[col][row] =  matrix[row][col];
            }

        }

        return export;
    }


    public static double[][] power(double[][] a, int n) {
        if (a.length != a[0].length || n < 0) {
            throw new IllegalArgumentException();
        }

        double[][] result = copyMatrix(a);

        for (int i = 1; i < n; i++) {
            result = multiply(result, a);
        }

        return result;
    }
    public static double[][] identityMatrix(int size){
        double[][] export = new double[size][size]  ;
        for (int i = 0; i < size; i++) {
            export[i][i] = 1;
        }
        return export;
    }

    public static double[][] gausJordanElimination(double[][] matrix) {
        return gausJordanElimination(matrix , 0);
    }

    public static double[][] gausJordanElimination(double[][] matrix,int extension) {

        if (extension > getColumnsCount(matrix) || extension < 0) {
            throw new IllegalArgumentException("extension is minus or bigger than matrix count");
        }

        int pivotRow = 0;

        for (int everyColumn = 0;  everyColumn < getColumnsCount(matrix) && pivotRow < getRowsCount(matrix) -extension;  everyColumn++) {

            int j = pivotRow;

            //prohození řádků
            while (j < getRowsCount(matrix) && matrix[j][everyColumn] == 0){
                j++;
            }

            if (j == getRowsCount(matrix)){
                continue;
            }

            swapRows(matrix, pivotRow, j);



            //předělání čísla na 1
            double multiplayer = 1.0 / matrix[pivotRow][everyColumn];

            for (int multiplyInRow = 0; multiplyInRow < getColumnsCount(matrix); multiplyInRow++) {
                matrix[pivotRow][multiplyInRow] *= multiplayer;
            }



            //odečítaní řádků
            for (int overideEveryRow = 0; overideEveryRow < getRowsCount(matrix); overideEveryRow++)
            {

                if(overideEveryRow != pivotRow)
                {

                    double factor = matrix[overideEveryRow][everyColumn];

                    for (int changingInRow = 0; changingInRow < getColumnsCount(matrix) ; changingInRow++)
                    {
                        matrix[overideEveryRow][changingInRow] = Round.roundClean(matrix[overideEveryRow][changingInRow] - matrix[pivotRow][changingInRow] * factor);
                    }
                }
            }

            pivotRow++;
        }

        return matrix;
    }

    public static double[][] inversion(double[][] matrix) {
        if (getColumnsCount(matrix)!=getRowsCount(matrix) ) {
            throw new IllegalArgumentException("Bad sizes of matrix");
        }
        if (determinant (matrix)==0 ) {
            throw new IllegalArgumentException("Matrix is singular");
        }

        double[][] inputMatrix = copyMatrix(matrix);
        double[][] exportMatrix = identityMatrix(getRowsCount(inputMatrix));



        int pivotRow = 0;

        for (int everyColumn = 0;  everyColumn < getColumnsCount(inputMatrix) && pivotRow < getRowsCount(inputMatrix) ;  everyColumn++) {

            int j = pivotRow;

            //prohození řádků
            while (j < getRowsCount(inputMatrix) && inputMatrix[j][everyColumn] == 0){
                j++;
            }

            if (j == getRowsCount(inputMatrix)){
                continue;
            }

            swapRows(inputMatrix, pivotRow, j);
            swapRows(exportMatrix, pivotRow, j);


            //předělání čísla na 1
            double multiplayer = 1.0 / inputMatrix[pivotRow][everyColumn];


            for (int multiplyInRow = 0; multiplyInRow < getColumnsCount(inputMatrix); multiplyInRow++) {
                inputMatrix[pivotRow][multiplyInRow] *= multiplayer;
                exportMatrix[pivotRow][multiplyInRow] *= multiplayer;
            }



            //odečítaní řádků
            for (int overideEveryRow = 0; overideEveryRow < getRowsCount(inputMatrix); overideEveryRow++)
            {

                if(overideEveryRow != pivotRow)
                {

                    double factor = inputMatrix[overideEveryRow][everyColumn];


                    for (int changingInRow = 0; changingInRow < getColumnsCount(inputMatrix) ; changingInRow++)
                    {
                        inputMatrix[overideEveryRow][changingInRow] = Round.roundClean(inputMatrix[overideEveryRow][changingInRow] - inputMatrix[pivotRow][changingInRow] * factor);
                        exportMatrix[overideEveryRow][changingInRow] = Round.roundClean(exportMatrix[overideEveryRow][changingInRow] - exportMatrix[pivotRow][changingInRow] * factor);
                    }
                }
            }

            pivotRow++;
        }

        return exportMatrix;
    }


    public static void swapRows(double[][] matrix,int row1 , int row2){
        for (int i = 0; i < getColumnsCount(matrix); i++) {
            double temp = matrix[row1][i];
            matrix[row1][i] =  matrix[row2][i];
            matrix[row2][i] = temp;

        }
    }


    public static double[] convertToVector(double[][] matrix){

        if(matrix.length == 0){
            throw new IllegalArgumentException("Classes.Matrix must not be empty");
        }
        if(matrix.length > 1 && matrix[0].length > 1){
            throw new IllegalArgumentException("Classes.Matrix mustn´t have sizes n*m ");
        }
        double[] export;

        if(matrix[0].length > 1){
            export = matrix[0];


        }else{
            export = new double[matrix.length];
            for (int i = 0; i < matrix.length; i++) {
                export[i] = matrix[i][0];
            }


        }

        return export;
    }


    public static int rank(double[][] matrix){
        int rank = 0;

        double[][] newMatrix = gausJordanElimination(copyMatrix(matrix));

        for (int row = 0; row < getRowsCount(newMatrix); row++)
        {
            for (int col = 0; col < getColumnsCount(newMatrix); col++)
            {
                if(newMatrix[row][col] != 0){
                    rank++;
                    break;
                }
            }
        }

        return rank;
    }






}
/*
todo
Metoda              	Obtížnost	Přínos
rank()	                Nízká   	Velký
isLinearlyIndependent()	Nízká	    Střední
polynomialInterpolation()	Střední	Velký
nullSpace()         	Vyšší	    Velký


 */