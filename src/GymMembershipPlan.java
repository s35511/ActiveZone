public class GymMembershipPlan extends MembershipPlan implements Freezable{
    private int entriesPerMonth;
    private boolean saunaAccess;

    public GymMembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew, int entriesPerMonth, boolean saunaAccess) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.entriesPerMonth = entriesPerMonth;
        this.saunaAccess = saunaAccess;
    }


    @Override
    public String getPlanType() {
        return "Gym Membership plan";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double monthlyPrice = super.getBaseMonthlyFee();
        monthlyPrice += entriesPerMonth*4;
        if(saunaAccess){
            monthlyPrice+=25;
        }
        if(super.isAutoRenew()){
            monthlyPrice-=10;
        }
        return monthlyPrice;
    }

    @Override
    public boolean canFreeze() {
        if(super.getMonths()>=3){
            return true;
        }
        return false;
    }
}
