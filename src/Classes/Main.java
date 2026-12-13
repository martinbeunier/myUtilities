package Classes;

import static Classes.GlifLanguage.*;

public class Main{
    public static void main(String[] args) {




     //   matrixTest();
     //   statisticsTest();
      //  textTest();
      //  epicRoundTest();
      //  rotateTest();
       // testUltimateRound();
       // crosProductTest();
       // logTest();
       // diabolicalGlifLanguageTest();
        matrixInversionEliminationTest();

        System.out.println("Matrix 1");
        double[][] matrix1 = {
                {2, 4, 6},
                {4, 10, 14},
                {6, 16, 24},
        };
        Matrix.printMatrix(Matrix.gausJordanElimination(matrix1));
        System.out.println(Matrix.rank(matrix1));

        System.out.println("Matrix 4");
        double[][] matrix4 = {
                {0, 2, 4},
                {2, 4, 6},
                {4, 8, 12}
        };
        Matrix.printMatrix(Matrix.gausJordanElimination(matrix4));
        System.out.println(Matrix.rank(matrix4));

        System.out.println("Matrix 6");
        double[][] matrix6 = {
                { 1.2,  0.5,  2.1},
                { 2.4,  1.1,  3.8},
                { 3.1,  1.8,  5.2},
                { 4.0,  2.2,  6.7},
                { 5.3,  2.9,  8.4},
        };
        Matrix.printMatrix(Matrix.gausJordanElimination(matrix6));
        System.out.println(Matrix.rank(matrix6));

        System.out.println("m2");
        double[][] m2 = {
                {1, 2, 3},
                {2, 4, 6},
                {0, 1, 2}
        };
// Očekávaný rank: 2
        Matrix.printMatrix(Matrix.gausJordanElimination(m2));
        System.out.println(Matrix.rank(m2));
        System.out.println("m3");
        double[][] m3 = {
                {1, 2, 3},
                {0, 0, 0},
                {0, 1, 2},
                {0, 0, 0}
        };
// Očekávaný rank: 2
        Matrix.printMatrix(Matrix.gausJordanElimination(m3));
        System.out.println(Matrix.rank(m3));
        System.out.println("m4");
        double[][] m4 = {
                {1, 2, 3, 4, 5},
                {2, 4, 6, 8, 10}
        };
// Očekávaný rank: 1
        Matrix.printMatrix(Matrix.gausJordanElimination(m4));
        System.out.println(Matrix.rank(m4));

        System.out.println("Matrix 7");
        double[][] matrix7 = {
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        };
        Matrix.printMatrix(Matrix.gausJordanElimination(matrix7));
        System.out.println(Matrix.rank(matrix7));

        System.out.println("m6");
        double[][] m6 = {
                {1, 2, 3},
                {4, 5, 6}
        };
        Matrix.printMatrix(Matrix.gausJordanElimination(m6));
        System.out.println(Matrix.rank(m6));


        System.out.println("m7");
        double[][] m7 = {
                {0.1, 0.2, 0.3},
                {0.4, 0.5, 0.6},
                {0.7, 0.8, 0.9}
        };
        Matrix.printMatrix(Matrix.gausJordanElimination(m7));
        System.out.println(Matrix.rank(m7));






        /* trash
        System.out.println(Classes.Round.roundClean2(Math.PI)); // vypsat celé
        System.out.println(Classes.Round.roundClean2(0.1/3.0)); // vpysat všechny 3
        System.out.println(Classes.Round.roundClean2(0.33333333331));  // vymazat 1
        System.out.println(Classes.Round.roundClean2(0.3333999999));  // zaokrouhlit na 0.3334
*/





    }

   public static void matrixInversionEliminationTest() {
        System.out.println("Matrix 1");
        double[][] matrix1 = {
                {2, 4, 6},
                {4, 10, 14},
                {6, 16, 24},
        };
        Matrix.printMatrix(matrix1);

        matrix1 = Matrix.gausJordanElimination(matrix1);

        Matrix.printMatrix(matrix1);

        System.out.println("Matrix 2");
        double[][] matrix2 = {
                {2, 4, -6},
                {0, -3, 5},
                {6, 10, 14}
        };
        Matrix.printMatrix(matrix2);

        matrix2 = Matrix.gausJordanElimination(matrix2);

        Matrix.printMatrix(matrix2);


        System.out.println("Matrix 2 swap rows");
        Matrix.printMatrix(matrix2);

        Matrix.swapRows(matrix2,0,1);

        Matrix.printMatrix(matrix2);

        System.out.println("Matrix 3");
        double[][] matrix3 = {
                {0, 2, 4},
                {2, 4, 6},
                {4, 9, 13}
        };
        Matrix.printMatrix(matrix3);

        matrix3 = Matrix.gausJordanElimination(matrix3);

        Matrix.printMatrix(matrix3);

        System.out.println("Matrix 4");
        double[][] matrix4 = {
                {0, 2, 4},
                {2, 4, 6},
                {4, 8, 12}
        };
        Matrix.printMatrix(matrix4);

        matrix4 = Matrix.gausJordanElimination(matrix4);

        Matrix.printMatrix(matrix4);

        System.out.println("Matrix 5");
        double[][] matrix5 = {
                {2, 3, 5, 7},
                {4, 7, 9, 13},
                {6, 11, 16, 23}
        };
        Matrix.printMatrix(matrix5);

        matrix5 = Matrix.gausJordanElimination(matrix5);

        Matrix.printMatrix(matrix5);

        System.out.println("Matrix 6");
        double[][] matrix6 = {
                { 1.2,  0.5,  2.1},
                { 2.4,  1.1,  3.8},
                { 3.1,  1.8,  5.2},
                { 4.0,  2.2,  6.7},
                { 5.3,  2.9,  8.4},
        };

        Matrix.printMatrix(matrix6);

        matrix6 = Matrix.gausJordanElimination(matrix6);

        Matrix.printMatrix(matrix6);

        System.out.println("Matrix 7");
        double[][] matrix7 = {
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        };
        Matrix.printMatrix(matrix7);

        matrix7 = Matrix.gausJordanElimination(matrix7);

        Matrix.printMatrix(matrix7);

        System.out.println("Matrix 8 inversion");
        double[][] matrix8 = {
                {2, 4, 6},
                {4, 10, 14},
                {6, 16, 24},
        };
        Matrix.printMatrix(matrix8);
        System.out.println("det = " + Matrix.determinant(matrix8));
        Matrix.printMatrix(Matrix.inversion(matrix8));


        inversionTest("Matrix 9", new double[][]{
                {4, 7},
                {2, 6},
        });

        inversionTest("Matrix 10", new double[][]{
                {4, 7, 2},
                {3, 6, 1},
                {2, 5, 3},
        });

        inversionTest("Matrix 11", new double[][]{
                {0, 2, 1},
                {1, 0, 0},
                {0, 1, 1},
        });

        inversionTest("Matrix 12", new double[][]{
                {2, 0, 0},
                {0, 4, 0},
                {0, 0, 5},
        });

        inversionTest("Matrix 13", new double[][]{
                {1.5, 2.5},
                {0.5, 1.5},
        });

        inversionTest("Matrix 14", new double[][]{
                {1, 2, 3, 4},
                {0, 1, 2, 3},
                {0, 0, 1, 2},
                {0, 0, 0, 1},
        });

        inversionTest("Matrix 15", new double[][]{
                {1, 2},
                {2, 4},
        });

        inversionTest("Matrix 16", new double[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
        });

        inversionTest("Matrix 17", new double[][]{
                {1, 2, 3},
                {4, 5, 6},
        });
    }

    static void inversionTest(String name, double[][] m) {
        System.out.println(name + " inversion");
        Matrix.printMatrix(m);
        try {
            System.out.println("det = " + Matrix.determinant(m));
            Matrix.printMatrix(Matrix.inversion(m));
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Chyba: " + e.getMessage());
        }
        System.out.println();
    }

    public static void diabolicalGlifLanguageTest(){
        int[] myNumbers4 = {2,3,2,1,3,4,5,6,8};

        double[][] myNumbers3 = {
                { 2,  1,  3,  0,  4},
                { 1,  3,  0,  2,  1},
                { 0,  2,  4,  1,  3},
                { 3,  0,  1,  5,  2},
                { 1,  4,  2,  3,  6}
        };



        System.out.println(Utilities.sum(myNumbers4));

        __( Σ (myNumbers4   ));



        __( II(myNumbers3));

        __(ƒ(II(-5)));
    }

    public static void crosProductTest(){
        double[] u = {1, 0, 0};
        double[] v = {0, 1, 0};

        Utilities.printArray(Vector.crossProduct(u,v));
    }
    public static void logTest(){
        System.out.println(Utilities.upLog(10,2));  // 4
        System.out.println(Utilities.downLog(10,2)); //3
        System.out.println(Utilities.upLog(16,2));  //4
        System.out.println(Utilities.downLog(16,2));//4
        System.out.println(Utilities.downLog(2,2)); //2

        System.out.println("extrem");
        System.out.println(Utilities.downLog(1,2));
        System.out.println(Utilities.downLog(0,2));
        System.out.println(Utilities.downLog(16,1));
        System.out.println(Utilities.downLog(16,0));
        System.out.println(Utilities.downLog(-16,1));
        System.out.println(Utilities.downLog(16,-1));

        System.out.println(Utilities.downLog(1600000000,2));
    }

    public static void testUltimateRound() {
        System.out.println("Treshold mode test:");
        if(true ) {
            System.out.println(Round.ultimateRound(2.5, RoundDirection.UpAndDown, TresholdMode.Up, Round.defaultRoundKey, Round.defaultTreshold)); //3
            System.out.println(Round.ultimateRound(2.5, RoundDirection.UpAndDown, TresholdMode.Stay, Round.defaultRoundKey, Round.defaultTreshold)); //2.5
            System.out.println(Round.ultimateRound(2.5, RoundDirection.UpAndDown, TresholdMode.Down, Round.defaultRoundKey, Round.defaultTreshold)); //2


            System.out.println(Round.ultimateRound(0.3, RoundDirection.UpAndDown, TresholdMode.Up, Round.defaultRoundKey, 30)); //1
            System.out.println(Round.ultimateRound(0.3, RoundDirection.UpAndDown, TresholdMode.Stay, Round.defaultRoundKey, 30)); //0.3
            System.out.println(Round.ultimateRound(0.3, RoundDirection.UpAndDown, TresholdMode.Down, Round.defaultRoundKey, 30)); // 0

            System.out.println(Round.ultimateRound(-2.5, RoundDirection.UpAndDown, TresholdMode.Up, Round.defaultRoundKey, Round.defaultTreshold)); //-2
            System.out.println(Round.ultimateRound(-2.5, RoundDirection.UpAndDown, TresholdMode.Stay, Round.defaultRoundKey, Round.defaultTreshold)); //-2.5
            System.out.println(Round.ultimateRound(-2.5, RoundDirection.UpAndDown, TresholdMode.Down, Round.defaultRoundKey, Round.defaultTreshold)); //-3


            System.out.println(Round.ultimateRound(-0.3, RoundDirection.UpAndDown, TresholdMode.Up, Round.defaultRoundKey, 30)); //0
            System.out.println(Round.ultimateRound(-0.3, RoundDirection.UpAndDown, TresholdMode.Stay, Round.defaultRoundKey, 30)); //-0.3
            System.out.println(Round.ultimateRound(-0.3, RoundDirection.UpAndDown, TresholdMode.Down, Round.defaultRoundKey, 30)); // -1
        }
        System.out.println("Extreme values");
        if(true) {
            System.out.println(Round.ultimateRound(0, RoundDirection.UpAndDown, TresholdMode.Down, Round.defaultRoundKey, Round.defaultTreshold));
            System.out.println(Round.ultimateRound(2.5, RoundDirection.UpAndDown, TresholdMode.Down, 0, Round.defaultTreshold));
            System.out.println(Round.ultimateRound(2.5, RoundDirection.UpAndDown, TresholdMode.Down, Round.defaultRoundKey, 0));
            System.out.println(Round.ultimateRound(2.5, RoundDirection.UpAndDown, TresholdMode.Down, Round.defaultRoundKey, 101));
            System.out.println(Round.ultimateRound(2.5, RoundDirection.UpAndDown, TresholdMode.Down, Round.defaultRoundKey, -100));
            System.out.println(Round.ultimateRound(2.5, RoundDirection.UpAndDown, TresholdMode.Down, Round.defaultRoundKey, 0.1));
        }

        System.out.println("Ai trasholdMode stay , roundKey 10,direction up and down");
        double roundKey = 10;


        double[][] tests = {
                {12, 10},
                {16, 20},
                {14.9, 10},
                {15, 15},
                {-12, -10},
                {-16, -20},
                {-14.9, -10},
                {-15, -15},
                {0, 0}
        };

        for (double[] test : tests) {

            double result = Round.ultimateRound(
                    test[0],
                    RoundDirection.UpAndDown,
                    TresholdMode.Stay,
                    roundKey,
                    Round.defaultTreshold
            );

            System.out.println(
                    "Input: " + test[0] +
                            " | Expected: " + test[1] +
                            " | Result: " + result +
                            " | " + (Math.abs(result - test[1]) < 0.000001 ? "OK" : "FAIL")
            );
        }

        System.out.println("plus infinity - ceil");


        double[][] tests2 = {
                // Kladná čísla
                {0.1, 1},
                {0.3, 1},
                {0.5, 1},
                {0.9, 1},
                {1.1, 2},
                {1.5, 2},
                {1.9, 2},
                {2.01, 3},
                {2.99, 3},

                // Záporná čísla
                {-0.1, 0},
                {-0.3, 0},
                {-0.5, 0},
                {-0.9, 0},
                {-1.1, -1},
                {-1.5, -1},
                {-1.9, -1},
                {-2.01, -2},
                {-2.99, -2},

                // Celá čísla
                {0, 0},
                {1, 1},
                {-1, -1},
                {10, 10},
                {-10, -10},

                // Velká a malá čísla
                {100.01, 101},
                {-100.01, -100},
                {0.001, 1},
                {-0.001, 0}

        };

        for (double[] test : tests2) {

            double result = (Round.ultimateRound(test[0],RoundDirection.PlusInfinity,TresholdMode.Up,Round.defaultRoundKey,Round.defaultTreshold)); //3


           System.out.println(
                    "Input: " + test[0] +
                            " | Expected: " + test[1] +
                            " | Result: " + result +
                            " | " + (Math.abs(result - test[1]) < 0.000001 ? "OK" : "FAIL")
            );
        }

        System.out.println("minus infinity - floor");

        double[][] tests3 = {
                // Kladná čísla
                {0.1, 0},
                {0.3, 0},
                {0.5, 0},
                {0.9, 0},
                {1.1, 1},
                {1.5, 1},
                {1.9, 1},
                {2.01, 2},
                {2.99, 2},

                // Záporná čísla
                {-0.1, -1},
                {-0.3, -1},
                {-0.5, -1},
                {-0.9, -1},
                {-1.1, -2},
                {-1.5, -2},
                {-1.9, -2},
                {-2.01, -3},
                {-2.99, -3},

                // Celá čísla
                {0, 0},
                {1, 1},
                {-1, -1},
                {10, 10},
                {-10, -10},

                // Velká a malá čísla
                {100.01, 100},
                {-100.01, -101},
                {0.001, 0},
                {-0.001, -1}
        };

        for (double[] test : tests3) {

            double result = Round.ultimateRound(
                    test[0],
                    RoundDirection.MinusInfinity,
                    TresholdMode.Up,
                    Round.defaultRoundKey,
                    Round.defaultTreshold
            );

            System.out.println(
                    "Input: " + test[0] +
                            " | Expected: " + test[1] +
                            " | Result: " + result +
                            " | " + (Math.abs(result - test[1]) < 0.000001 ? "OK" : "FAIL")
            );
        }

        System.out.println("ToZero - down");

        double[][] tests4 = {
                // Kladná čísla
                {0.1, 0},
                {0.3, 0},
                {0.5, 0},
                {0.9, 0},
                {1.1, 1},
                {1.5, 1},
                {1.9, 1},
                {2.01, 2},
                {2.99, 2},

                // Záporná čísla
                {-0.1, 0},
                {-0.3, 0},
                {-0.5, 0},
                {-0.9, 0},
                {-1.1, -1},
                {-1.5, -1},
                {-1.9, -1},
                {-2.01, -2},
                {-2.99, -2},

                // Celá čísla
                {0, 0},
                {1, 1},
                {-1, -1},
                {10, 10},
                {-10, -10},

                // Velká a malá čísla
                {100.01, 100},
                {-100.01, -100},
                {0.001, 0},
                {-0.001, 0},

                // Přesné násobky
                {2.0, 2},
                {-2.0, -2},
                {5.0, 5},
                {-5.0, -5}
        };

        for (double[] test : tests4) {

            double result = Round.ultimateRound(
                    test[0],
                    RoundDirection.ToZero,
                    TresholdMode.Down,
                    Round.defaultRoundKey,
                    Round.defaultTreshold
            );

            System.out.println(
                    "Input: " + test[0] +
                            " | Expected: " + test[1] +
                            " | Result: " + result +
                            " | " + (Math.abs(result - test[1]) < 0.000001 ? "OK" : "FAIL")
            );
        }


        System.out.println("from zero - up");

        double[][] tests5 = {
                // Kladná čísla
                {0.1, 1},
                {0.3, 1},
                {0.5, 1},
                {0.9, 1},
                {1.1, 2},
                {1.5, 2},
                {1.9, 2},
                {2.01, 3},
                {2.99, 3},

                // Záporná čísla
                {-0.1, -1},
                {-0.3, -1},
                {-0.5, -1},
                {-0.9, -1},
                {-1.1, -2},
                {-1.5, -2},
                {-1.9, -2},
                {-2.01, -3},
                {-2.99, -3},

                // Celá čísla
                {0, 0},
                {1, 1},
                {-1, -1},
                {10, 10},
                {-10, -10},

                // Velká a malá čísla
                {100.01, 101},
                {-100.01, -101},
                {0.001, 1},
                {-0.001, -1},

                // Přesné násobky
                {2.0, 2},
                {-2.0, -2},
                {5.0, 5},
                {-5.0, -5}
        };

        for (double[] test : tests5) {

            double result = Round.ultimateRound(
                    test[0],
                    RoundDirection.FromZero,
                    TresholdMode.Down,
                    Round.defaultRoundKey,
                    Round.defaultTreshold
            );

            System.out.println(
                    "Input: " + test[0] +
                            " | Expected: " + test[1] +
                            " | Result: " + result +
                            " | " + (Math.abs(result - test[1]) < 0.000001 ? "OK" : "FAIL")
            );
        }

        System.out.println("universal round tests");

        double[][] tests6 = {
                // roundKey = 2, treshold = 70
                {0.5, 0, 2, 70},
                {1.3, 0, 2, 70}, //fail
                {1.4, 2, 2, 70},
                {1.5, 2, 2, 70},
                {-1.3, 0, 2, 70}, //fail
                {-1.4, 0, 2, 70},
                {-1.5, -2, 2, 70},

                // roundKey = 5, treshold = 20
                {0.9, 0, 5, 20},
                {1, 5, 5, 20},
                {1.1, 5, 5, 20}, //fail
                {4, 5, 5, 20},
                {-0.9, 0, 5, 20},
                {-1, 0, 5, 20},
                {-1.1, -5, 5, 20}, //fail

                // roundKey = 0.5, treshold = 70
                {0.2, 0, 0.5, 70},
                {0.35, 0.5, 0.5, 70},
                {0.4, 0.5, 0.5, 70},
                {-0.2, 0, 0.5, 70},
                {-0.35, 0, 0.5, 70},
                {-0.4, -0.5, 0.5, 70},

                // roundKey = 0.1, treshold = 30
                {0.02, 0, 0.1, 30},
                {0.03, 0.1, 0.1, 30},
                {0.04, 0.1, 0.1, 30},
                {-0.02, 0, 0.1, 30},
                {-0.03, 0, 0.1, 30},
                {-0.04, -0.1, 0.1, 30},

                // roundKey = 100, treshold = 75
                {74, 0, 100, 75},
                {75, 100, 100, 75},
                {76, 100, 100, 75},
                {-74, 0, 100, 75},
                {-75, 0, 100, 75},
                {-76, -100, 100, 75}
        };

        for (double[] test : tests6) {

            double result = Round.ultimateRound(
                    test[0],
                    RoundDirection.UpAndDown,
                    TresholdMode.Up,
                    test[2],
                    test[3]
            );

            System.out.println(
                    "Input: " + test[0] +
                            " | Expected: " + test[1] +
                            " | Result: " + result +
                            " | " + (Math.abs(result - test[1]) < 0.000001 ? "OK" : "FAIL")
            );
        }



    }
    public static void matrixTest() {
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
        // Classes.Matrix.printMatrix(Classes.Matrix.multiplyAV(mask,vector));
        // Classes.Matrix.printMatrix(Classes.Matrix.multiplyVA(mask,vector2));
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
    }
    public static void statisticsTest() {
        int[] myNumbers4 = {2,3,2,1,3,4,5,6,8};
        double[] myNumbers5 = {2,3,2,1,3,4,5,6,8};
        System.out.println(Utilities.nextMin(myNumbers4,5));
        System.out.println(Utilities.nextMax(myNumbers4,5));

        Utilities.printArray(Utilities.removeDuplicates(myNumbers4));


        System.out.println(Utilities.median(myNumbers5));
        System.out.println(Utilities.product(myNumbers4));

        System.out.println(Utilities.weightedAverage(myNumbers5,myNumbers5));
    }

    public static void textTest() {
        String text = "Ahojk";
        System.out.println(Useless.left(text, 2));
        System.out.println(Useless.right(text, 3));
    }
    public static void epicRoundTest(){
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


        System.out.println("epic round - MROUND");

        double[][] tests7 = {
                // roundKey = 1
                {0.1, 0, 1},
                {0.3, 0, 1},
                {0.49, 0, 1},
                {0.5, 0, 1},
                {0.7, 1, 1},
                {1.1, 1, 1},
                {1.5, 1, 1},
                {2.5, 2, 1},

                // Záporná čísla
                {-0.1, 0, 1},
                {-0.3, 0, 1},
                {-0.49, 0, 1},
                {-0.5, 0, 1},
                {-0.7, -1, 1},
                {-1.1, -1, 1},
                {-1.5, -1, 1},
                {-2.5, -2, 1},

                // roundKey = 2
                {0.7, 0, 2},
                {1.1, 2, 2},
                {1.9, 2, 2},
                {2.9, 2, 2},
                {3.0, 2, 2},
                {3.1, 4, 2},
                {4.9, 4, 2},
                {5.0, 4, 2},
                {5.1, 6, 2},

                // Záporná čísla roundKey = 2
                {-0.7, 0, 2},
                {-1.1, -2, 2},
                {-1.9, -2, 2},
                {-2.9, -2, 2},
                {-3.0, -2, 2},
                {-3.1, -4, 2},
                {-4.9, -4, 2},
                {-5.0, -4, 2},
                {-5.1, -6, 2},

                // roundKey = 5
                {1, 0, 5},
                {2.4, 0, 5},
                {2.5, 0, 5},
                {3, 5, 5},
                {7.4, 5, 5},
                {7.5, 5, 5},
                {12.5, 10, 5},

                // Záporná čísla roundKey = 5
                {-1, 0, 5},
                {-2.4, 0, 5},
                {-2.5, 0, 5},
                {-3, -5, 5},
                {-7.4, -5, 5},
                {-7.5, -5, 5},
                {-12.5, -10, 5},

                // roundKey = 0.5
                {0.1, 0, 0.5},
                {0.24, 0, 0.5},
                {0.25, 0, 0.5},
                {0.3, 0.5, 0.5},
                {0.74, 0.5, 0.5},
                {0.75, 0.5, 0.5},
                {-0.25, 0, 0.5},
                {-0.75, -0.5, 0.5},

                // roundKey = 10
                {4, 0, 10},
                {5, 0, 10},
                {14, 10, 10},
                {15, 10, 10},
                {24, 20, 10},
                {25, 20, 10},
                {-5, 0, 10},
                {-15, -10, 10},
                {-25, -20, 10},

                // Celá čísla
                {0, 0, 1},
                {10, 10, 1},
                {-10, -10, 1},
                {100, 100, 10},
                {-100, -100, 10},

                // Záporný roundKey
                {4, 5, -5},
                {-4, -5, -5}
        };

        for (double[] test : tests7) {

            double result = Round.epicRound(test[0], test[2]);

            System.out.println(
                    "Input: " + test[0] +
                            " | Expected: " + test[1] +
                            " | Result: " + result +
                            " | " + (Math.abs(result - test[1]) < 0.000001 ? "OK" : "FAIL")
            );
        }

    }

    public static void rotateTest(){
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
        //Classes.Utilities.printArray(myNumbers6);
        System.out.println("liché pole");
        Utilities.printArray(Utilities.rotateArray(myNumbers7,4));
        Utilities.printArray(Utilities.rotateArray(myNumbers7,20));
        Utilities.printArray(Utilities.rotateArray(myNumbers7,-3));
        Utilities.printArray(Utilities.rotateArray(myNumbers7,-12));
        Utilities.printArray(Utilities.rotateArray(myNumbers7,21));
    }

}