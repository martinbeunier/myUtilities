package Classes;

public class Round {

public static final double defaultTreshold = 50;
    public static final double defaultRoundKey = 1;
    private static double roundClean(double number) {
       /* return BigDecimal.valueOf(number)
                .setScale(12, RoundingMode.HALF_UP)
                .doubleValue();*/
        return ((double)((long)(number * 10000000))/10000000);
    }
    public static double roundClean2(double number) {

        System.out.println(roundClean(number));
        String text = "";
        text = String.valueOf(number);

        String patern = "";


        for (int i = 0; i < text.length(); i++) { //todo detekce paternu , vymazání chybové části
            if(text.charAt(i)=='.'){
              patern = text.substring(i+1,text.length());

                break;
            }
        }

        System.out.println("patern :" +patern);
         patern = paternRecognition(patern);
        System.out.println("sample :" +patern);

        return Double.parseDouble(text.replace(',', '.'));
    }

    public static String paternRecognition(String patern){
//if 999999 return 0
        String sample = String.valueOf(patern.charAt(0));

        String newSample = "";

        int newSampleMaxSize = 6;
        int k = 0;
        int sameNumber = 0;
        for (int i = 1; i < patern.length(); i++)
        {

        k++;

        if(sample.equals(String.valueOf(patern.charAt(k)))){
            sameNumber++;
            sample=String.valueOf(patern.charAt(k));
        }

        if(k>=newSampleMaxSize){
            if(sameNumber > 5){
            sameNumber--;
            }else {
                newSample = patern.substring(0, k);
                break;
            }
        }





        }

        return newSample;
    }

    /**
     * rounding key is multiple .
     * rounding is on that multiple .
     * treshold is rounded down
     * inspired by Excel MRound
     * @param number
     * @param roundKey
     * @return
     */
    public static double epicRound(double number,double roundKey){
        if (roundKey == 0) { //todo změnit smyčky na výpočet násobku
            return 0;
        }

        roundKey = Math.abs(roundKey);
        double newKey = 0;
        int iterationsMaximum = 2000000000; //2 miliarda
        int i = 0;
        if(number >= 0)
        {
         /*   double multiple = number / roundKey;
             newKey = Math.ceil(multiple) * roundKey;*/
            while (number > newKey && i < iterationsMaximum) {
                newKey = newKey + roundKey;
                i++;
            }

            if(i>=2000000000)return number;


            if (Math.abs(number - newKey) < Math.abs(number - (newKey - roundKey))) {
                return roundClean(newKey);
            } else {
                return roundClean(newKey - roundKey);
            }


        }else
        {


            while (number < newKey && i < iterationsMaximum) {
                newKey = newKey - roundKey;
                i++;
            }

            if(i>=2000000000)return number;

            if ((number - newKey) < ((newKey + roundKey) - number))  {
                return roundClean(newKey);
            } else {
                return roundClean(newKey + roundKey);
            }


        }

        //return number;
    }
    public static double placesRound(double number, int decimalPlaces) {
        return epicRound(number, Math.pow(10, -decimalPlaces));

    }


    /**
     *
     * roundDirection have priority over tresholdMode and treshold
     * roundDirection modifies roundKey
     *
     * → output
     * @param number
     * @param roundDirection
     * input = 1.5
     * UpAndDown → depends on tresholdMode
     * PlusInfinity → 2 (ceil)
     * MinusInfinity → 1 (floor)
     * FromZero → 2 (up)
     * ToZero → 1 (down)
     * @param tresholdMode
     *  input = 0.5
     *  Up →  1
     *  Stay →  0.5
     *  Down →  0
     * @param roundKey
     * You can set multiple which is used to rounding
     * Default roundKey = 1
     * if roundkey is 2
     * input 0.7 → 0
     * input 1.1 → 2
     * @param treshold 0-100
     * Default treshold = 50
     * if roundKey = 1 and treshold = 70
     * then input 0.6 → 0 , input 0.8 → 1
     * @return
     */
    public static double ultimateRound(double number,RoundDirection roundDirection,TresholdMode tresholdMode,double roundKey , double treshold){

        if (roundKey == 0) {
         /*   new IllegalArgumentException(
                    "RoundingKey should be not zero"
            ).printStackTrace();*/
            return 0;
        }
        if (treshold < 0 || treshold > 100) {
         /*   new IllegalArgumentException(
                    "Treshold should be in range (0,100)"
            ).printStackTrace();*/
        }

        number = roundClean(number);
        roundKey = Math.abs(roundKey);
        double newKey = 0;
        int iterationsMaximum = 2000000000; //2 miliarda
        int i = 0;
        double boundary = 0;

        if(number > 0) {

            while (number > newKey && i < iterationsMaximum) { //todo změnit smyčky na výpočet násobku //ale možná jsou smyčky přesnější

                newKey = newKey + roundKey;
                i++;
            }
            boundary = roundClean(newKey - roundKey + roundKey * treshold / 100);
        }else
        {

            while (number < newKey && i < iterationsMaximum) {
                newKey = newKey - roundKey;
                i++;
            }
            boundary = roundClean(newKey + roundKey - roundKey * treshold / 100);
        }
    // System.out.println("new key : " + newKey + " key : "+ roundKey + " boundary : " + boundary);

        if(i>=2000000000)return number;


        switch(roundDirection) {
            case UpAndDown:
            if (number > 0) {

               // System.out.println(newKey - roundKey + roundKey * treshold / 100 + " " + number);

                if (number == boundary) { //pridat nasobek

                    switch (tresholdMode) {
                        case Up:
                            return roundClean(newKey);

                        case Stay:

                            return roundClean( number);
                        case Down:
                            return roundClean(newKey - roundKey);
                    }
                }
            } else {
             //   System.out.println(newKey + roundKey - roundKey * treshold / 100 + " " + number);
                if (number == boundary) { //pridat nasobek

                    switch (tresholdMode) {
                        case Up:
                            return roundClean(newKey + roundKey);

                        case Stay:

                            return roundClean(number);
                        case Down:
                            return roundClean(newKey);
                    }
                }
            }
                if(number > 0)
                {
                    if (number  > boundary) {
                        return roundClean(newKey);
                    } else {
                        return roundClean(newKey - roundKey);
                    }
                }
                else
                {
                    if (number <  boundary) {
                        return roundClean(newKey);
                    } else {
                        return roundClean(newKey + roundKey);
                    }
                }


            case PlusInfinity:
                if(number > 0)
                {
                        return roundClean(newKey);
                }
                else
                {

                    if(number == newKey){return number;};
                        return roundClean(newKey + roundKey);

                }
            case MinusInfinity:
                if(number > 0)
                {


                    if(number == newKey)return number;
                    return roundClean(newKey - roundKey);
                }
                else
                {

                    return roundClean(newKey);

                }
            case ToZero:
                if(number > 0)
                {
                    if(number == newKey)return number;
                    return roundClean(newKey - roundKey);
                }
                else
                {
                    if(number == newKey){return number;};
                    return roundClean(newKey + roundKey);

                }
            case FromZero:
                if(number > 0)
                {
                    return roundClean(newKey);
                }
              else
                {
                return roundClean(newKey);
             }
        }


        return roundClean(0);
    }

    public static double ultimateRoundAIoptimized(double number,RoundDirection roundDirection,TresholdMode tresholdMode,double roundKey , double treshold){

        if (roundKey == 0) {
         /*   new IllegalArgumentException(
                    "RoundingKey should be not zero"
            ).printStackTrace();*/
            return 0;
        }
        if (treshold < 0 || treshold > 100) {
         /*   new IllegalArgumentException(
                    "Treshold should be in range (0,100)"
            ).printStackTrace();*/
        }

        number = roundClean(number);
        roundKey = Math.abs(roundKey);
        //  double newKey = 0;
        int iterationsMaximum = 2000000000; //2 miliarda
        int i = 0;
        // double boundary = 0;

        double newKey;
        double quotient = number / roundKey;

// původní limit iterací (2 miliardy) zůstává zachován
        //  if (Math.abs(quotient) >= 2000000000d) return number;

        long k = (long) quotient; // přetypování ořezává směrem k nule

        if (number > 0) {
            // smyčka končila na nejbližším násobku >= number
            if (k * roundKey < number) k++;
            newKey = k * roundKey;
        } else {
            // smyčka končila na nejbližším násobku <= number
            if (k * roundKey > number) k--;
            newKey = k * roundKey;
        }

        double boundary;
        if (number > 0) {
            boundary = roundClean(newKey - roundKey + roundKey * treshold / 100);
        } else {
            boundary = roundClean(newKey + roundKey - roundKey * treshold / 100);
        }
        // System.out.println("new key : " + newKey + " key : "+ roundKey + " boundary : " + boundary);

        // if(i>=2000000000)return number;


        switch(roundDirection) {
            case UpAndDown:
                if (number > 0) {

                    // System.out.println(newKey - roundKey + roundKey * treshold / 100 + " " + number);

                    if (number == boundary) { //pridat nasobek

                        switch (tresholdMode) {
                            case Up:
                                return roundClean(newKey);

                            case Stay:

                                return roundClean( number);
                            case Down:
                                return roundClean(newKey - roundKey);
                        }
                    }
                } else {
                    //   System.out.println(newKey + roundKey - roundKey * treshold / 100 + " " + number);
                    if (number == boundary) { //pridat nasobek

                        switch (tresholdMode) {
                            case Up:
                                return roundClean(newKey + roundKey);

                            case Stay:

                                return roundClean(number);
                            case Down:
                                return roundClean(newKey);
                        }
                    }
                }
                if(number > 0)
                {
                    if (number  > boundary) {
                        return roundClean(newKey);
                    } else {
                        return roundClean(newKey - roundKey);
                    }
                }
                else
                {
                    if (number <  boundary) {
                        return roundClean(newKey);
                    } else {
                        return roundClean(newKey + roundKey);
                    }
                }


            case PlusInfinity:
                if(number > 0)
                {
                    return roundClean(newKey);
                }
                else
                {

                    if(number == newKey){return number;};
                    return roundClean(newKey + roundKey);

                }
            case MinusInfinity:
                if(number > 0)
                {


                    if(number == newKey)return number;
                    return roundClean(newKey - roundKey);
                }
                else
                {

                    return roundClean(newKey);

                }
            case ToZero:
                if(number > 0)
                {
                    if(number == newKey)return number;
                    return roundClean(newKey - roundKey);
                }
                else
                {
                    if(number == newKey){return number;};
                    return roundClean(newKey + roundKey);

                }
            case FromZero:
                if(number > 0)
                {
                    return roundClean(newKey);
                }
                else
                {
                    return roundClean(newKey);
                }
        }


        return roundClean(0);
    }


    //možné parametry : vše dolů ,vše nahoru , střed dolů , střed nahoru , střed nechat
    //podle násobku , nastavitelný treshhold např 70% nahoru a 30 % dolu

    //bullshit odd/even
}
