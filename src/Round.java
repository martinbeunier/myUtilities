public class Round {


    private static double roundClean(double number) {
       /* return BigDecimal.valueOf(number)
                .setScale(12, RoundingMode.HALF_UP)
                .doubleValue();*/
        return ((double)((long)(number * 10000000))/10000000);
    }

    public static double epicRound(double number,double roundKey){ //inspired by excel mround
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

            roundKey = roundKey;
            while (number < newKey && i < iterationsMaximum) {
                newKey = newKey - roundKey;
                i++;
            }

            if(i>=2000000000)return number;

            if ((number - newKey) < (  (newKey + roundKey)-number)) {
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
}
