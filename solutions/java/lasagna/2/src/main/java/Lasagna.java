
public class Lasagna {
    private static final int EXPECTED_MINUTES_IN_OVEN = 40;
    private static final int PREPARATION_TIME=2;
    public int expectedMinutesInOven(){
        return EXPECTED_MINUTES_IN_OVEN;
    }
    public int remainingMinutesInOven(int actual_minutes){
        return expectedMinutesInOven()- actual_minutes;
    }

    public int preparationTimeInMinutes(int layers){
            return layers*PREPARATION_TIME;
    }
    public int totalTimeInMinutes(int layers,int in_oven){
        return preparationTimeInMinutes(layers)+in_oven;
    }
}
