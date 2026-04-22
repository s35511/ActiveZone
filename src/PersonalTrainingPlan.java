public class PersonalTrainingPlan extends MembershipPlan {
    private int sessionsPerMonth;
    private int trainerLevel;
    private boolean dietConsultationIncluded;

    public PersonalTrainingPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew, int sessionsPerMonth, int trainerLevel, boolean dietConsultationIncluded) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.sessionsPerMonth = sessionsPerMonth;
        this.trainerLevel = trainerLevel;
        this.dietConsultationIncluded = dietConsultationIncluded;
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double monthlyPrice = super.getBaseMonthlyFee();
        monthlyPrice += sessionsPerMonth*70;
        if(trainerLevel==2){
            monthlyPrice+=90;
        }
        if(trainerLevel==3){
            monthlyPrice+=180;
        }
        if(dietConsultationIncluded){
            monthlyPrice+=50;
        }
        if(super.isAutoRenew()){
            monthlyPrice-=15;
        }
        return monthlyPrice;
    }

    @Override
    public String getPlanType() {
        return "Personal training plan";
    }
}
