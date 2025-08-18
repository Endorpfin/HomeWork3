//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        //#1
            int i = 2;
            byte b = 3;
            short s = 4;
            long l = 5;
            float f = 6f;
            double d = 7;
            System.out.println("Значение переменной с типом i равно " + i +
                    " Значение переменной с типом b равно " + b +
                    " Значение переменной с типом s равно " + s +
                    " Значение переменной с типом l равно " + l +
                    " Значение переменной с типом f равно " + f +
                    " Значение переменной с типом d равно " + d);
            //#2
        float ff = 27.12f;
        long ll = 987678965549L;
        float fff = 2.786f;
        short ss = 569;
        short sss = -159;
        short ssss = 27897;
        byte bb = 67;
        System.out.println(ff + " z "+ ll + " Z " + fff + " Z " + ss + " z " + sss + " z " + ssss
                + " z " + bb);

        //#3
        byte LP = 23;
        byte AS = 27;
        byte EA = 30;
        int general = LP + AS + EA;
        short sheet = 480;
        int studentSheet = sheet / general;
        System.out.println(studentSheet);

        //#4
        byte efficiency = 16; //производительность за 2 минуты
        int productivityMinute = efficiency / 2;
        int productivityHour = productivityMinute * 60;
        long productivityDay = productivityHour * 24;
        long productivityMonth = productivityDay * 30;
        int productivityMinute20 = productivityHour / 3;
        long productivityDay3 = productivityDay * 3;
        System.out.println("За 20 минут машина произвела " + productivityMinute20 + " штук бутылок");
        System.out.println("За сутки машина произвела " + productivityDay + " штук бутылок");
        System.out.println("За 3 дня машина произвела " + productivityDay3 + " штук бутылок");
        System.out.println("За месяц машина произвела " + productivityMonth + " штук бутылок");

        //#5
        byte paint = 120;
        byte whitePaintClass = 2;
        byte brownPaintClass = 4;
        int paintClass = whitePaintClass + brownPaintClass;
        int clas = paint / paintClass;
        int whitePaint = clas * whitePaintClass;
        int brownPaint = clas * brownPaintClass;
        System.out.println("В школе, где " + clas + " классов, нужно "
                + whitePaint + " банок белой краски и " + brownPaint + " банок коричневой краски");

        //#6
        byte weightGrBanana = 80;
        int weightGrBanana5 = weightGrBanana * 5;
        byte weightMlMilk = 100;
        float weightGrMilk= 105 / (float)weightMlMilk;
        float weightGrMilk200 = weightGrMilk * 200;
        byte weightGrIceCreamBriquette = 100;
        int weightGrIceCreamBriquette2 = weightGrIceCreamBriquette * 2;
        byte weightGrEggs = 70;
        short weightGrEggs4 = 70 * 4;
        float weightGrBreakfast = weightGrBanana5 + weightGrMilk200 + weightGrIceCreamBriquette2
                + weightGrEggs4;
        float weightKgBreakfast = weightGrBreakfast / 1000;
        System.out.println("Завтрак спортсмена в граммах весит " + weightGrBreakfast +
                " а в килограммах " + weightKgBreakfast);

        //#7
        byte loseWeight = 7;
        float loseWeightDay1 = 0.250f;
        float loseWeightDay2 = 0.500f;
        float lose250 = loseWeight / loseWeightDay1;
        float lose500 = loseWeight / loseWeightDay2;
        float days = (lose250 + lose500) / 2;
        System.out.println("Если спортсмен будет худеть на " + loseWeightDay1 +
                " гр в день, то ему понадобится " + lose250 + " дней");
        System.out.println("Если спортсмен будет худеть на " + loseWeightDay2 +
                " гр в день, то ему понадобится " + lose500 + " дней");
        System.out.println("В среднем спортмену понадобится " + days +
                " день, чтобы достигнуть результата");

        //#8
        int masha = 67760;
        int mashaYear = masha * 12;

        int denis = 83690;
        int denisYear = denis * 12;

        int kristina = 76230;
        int kristinaYear = kristina * 12;

        byte promotion = 10;
        float promotionMasha = ((float)masha / 100) * promotion;
        float promotionDenis = ((float)denis / 100) * promotion;
        float promotionKristina = ((float)kristina) / 100 * promotion;
        float mashaPromotionMonth = masha + (float)promotionMasha;
        float denisPromotionMonth = denis + (float)promotionDenis;
        float kristinaPromotionMonth = kristina + (float)promotionKristina;
        float mashaPromotionYear = mashaPromotionMonth * 12;
        float denisPromotionYear = denisPromotionMonth * 12;
        float kristinaPromotionYear = kristinaPromotionMonth * 12;

        float mashaIncomeDifference = mashaPromotionYear - mashaYear;
        float denisIncomeDifference = denisPromotionYear - denisYear;
        float kristinaIncomeDifference = kristinaPromotionYear - kristinaYear;

        System.out.println("Маша в год теперь получает " + mashaPromotionYear +
                " рублей. Годовой доход вырос на " + mashaIncomeDifference + " рублей");
        System.out.println("Денис в год теперь получает " + denisPromotionYear +
                " рублей. Годовой доход вырос на " + denisIncomeDifference + " рублей");
        System.out.println("Кристина в год теперь получает " + kristinaPromotionYear +
                " рублей. Годовой доход вырос на " + kristinaIncomeDifference + " рублей");

    }
}