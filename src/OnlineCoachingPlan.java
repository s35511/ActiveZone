public class OnlineCoachingPlan extends MembershipPlan implements RemoteAccess{
    private int videoConsultations;
    private boolean mealPlanIncluded;
    private boolean recordedLibraryAccess;

    public OnlineCoachingPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew, int videoConsultations, boolean mealPlanIncluded, boolean recordedLibraryAccess) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.videoConsultations = videoConsultations;
        this.mealPlanIncluded = mealPlanIncluded;
        this.recordedLibraryAccess = recordedLibraryAccess;
    }

    @Override
    public String getPlanType() {
        return "Online coaching plan";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double monthlyPrice = super.getBaseMonthlyFee();
        monthlyPrice += videoConsultations*45;
        if(mealPlanIncluded){
            monthlyPrice+=60;
        }
        if(recordedLibraryAccess){
            monthlyPrice+=20;
        }
        if(super.isAutoRenew()){
            monthlyPrice-=12;
        }
        return monthlyPrice;
    }

    @Override
    public boolean hasOnlineAccess() {
        return true;
    }
}
