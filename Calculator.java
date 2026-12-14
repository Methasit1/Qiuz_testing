
public class Calculator {

    public void validate(int systolic, int diastolic) {
        if(systolic < 70 || systolic > 250){
            throw new IllegalArgumentException();
        }

        if(diastolic < 40 || diastolic > 150){
            throw new  IllegalArgumentException();
        }

        if(systolic < diastolic){
            throw new  IllegalArgumentException();
        }

    }

    public BpCategory classify(int systolic, int diastolic) {
        if (systolic >= 140 || diastolic >= 90) {
            return BpCategory.HIGH;
        }
        else if(systolic < 90 || diastolic < 60){
            return  BpCategory.LOW;
        }
        else if(systolic >= 120 || diastolic >= 80){
            return  BpCategory.AT_RISK;
        }
        else{
            return BpCategory.NORMAL;
        }
    }

    public double calculateMap(int systolic, int diastolic) {
        double MAP = (systolic + 2 * diastolic) / 3.0;
        return MAP;
    }

}