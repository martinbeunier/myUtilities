package Classes;




public class GlifLanguage{ //good idea but diabolical class

    final double π = Math.PI;
    final double ε = Math.E;



    public static int Σ(int[] nums){
       return Utilities.sum(nums);
    }

    public static int Π(int[] nums){
        return Utilities.product(nums);
    }

    public static int Δ(int number){
        return Memes.derivate(number);
    }


    public static void __(String text){
        System.out.println(text);
    }
    public static void __(int text){
        System.out.println(text);
    }

    public static void __(double text){
        System.out.println(text);
    }

    public static double II (double[][] matrix) {
    return Matrix.determinant(matrix);
    }

    public static int II (int number) {
        return Math.abs(number);
    }

    public static int ƒ(int number) {
        return Utilities.factorial(number);
    }


    public static boolean Γ(boolean a) {
        return !a;
    }

    public static boolean Λ(boolean a, boolean b) {
        return a && b;
    }

    public static boolean γ(boolean a, boolean b) {
        return a || b;
    }

    public static boolean Θ(boolean a, boolean b) {
        return a ^ b;
    }

    public static boolean Ξ(boolean a, boolean b) {
        return a == b;
    }


    //ℕ
}
