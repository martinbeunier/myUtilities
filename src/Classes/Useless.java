package Classes;

public class Useless {

    public static int fibonaci(int n){


        if(n == 0){return 0;}
        if(n == 1){return 1;}


        if(n>1)         {
            return fibonaci(n - 1) + fibonaci(n-2);
        }
        return 1;




    }
    public static String left(String text,int length){
        String newText = "";

        if(length>text.length())
        {
            length = text.length();
        }

        for (int i = 0; i < length; i++) {
            newText = newText + text.charAt(i);
        }


        return newText;
    }

    public static String right(String text,int length){
        String newText = "";

        if(length>text.length())
        {
            length = text.length();
        }

        for (int i =text.length() -1; i > text.length()- length-1 ; i--) {
            newText = newText + text.charAt(i);
        }


        return flip(newText);
    }
    public static String flip(String text){

        String newText = "";


        for (int i = text.length()-1; i >= 0; i--) {
            newText = newText + text.charAt(i);
        }

        return newText;
    }


}
